package cn.hit.bizcustomerrecommendationnew.service;

import cn.hit.bizcustomerrecommendationnew.config.DashScopeConfig;
import cn.hit.bizcustomerrecommendationnew.dto.RecommendationRequest;
import cn.hit.bizcustomerrecommendationnew.entity.Dish;
import cn.hit.bizcustomerrecommendationnew.dto.RecommendationResponse;
import cn.hit.bizcustomerrecommendationnew.mapper.RecommendationMapper;
import cn.hit.bizcustomerrecommendationnew.config.DifyApiClient;
import com.alibaba.dashscope.aigc.generation.Generation;
import com.alibaba.dashscope.aigc.generation.GenerationParam;
import com.alibaba.dashscope.aigc.generation.GenerationResult;
import com.alibaba.dashscope.common.Message;
import com.alibaba.dashscope.common.Role;
import com.alibaba.dashscope.exception.ApiException;
import com.alibaba.dashscope.exception.InputRequiredException;
import com.alibaba.dashscope.exception.NoApiKeyException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class RecommendationService {


    private final DashScopeConfig dashScopeConfig;

    @Autowired
    private  RecommendationMapper recommendationMapper;

    public RecommendationService(DashScopeConfig dashScopeConfig) {
        this.dashScopeConfig = dashScopeConfig;
    }

    public String chatWithQwen(String userMessage) throws ApiException, NoApiKeyException, InputRequiredException {
        Generation gen = new Generation();
        System.out.println();

        Message systemMsg = Message.builder()
                .role(Role.SYSTEM.getValue())
                .content("你是一个菜品推荐系统助手。请从用户输入中提取：" +
                        "flavor（酸/甜/苦/辣/咸香/酸甜/甜咸/酸辣/甜辣，等等）" +
                        "isVegetarian（true/false）" +
                        "keywords（数组形式）"+
                        "输出格式为JSON对象，如果提取不到就不需要有此字段。" +
                        "只返回一个json，不要有其他内容，json格式要完整。")
                .build();

        Message userMsg = Message.builder()
                .role(Role.USER.getValue())
                .content(userMessage)
                .build();

        GenerationParam param = GenerationParam.builder()
                .apiKey(dashScopeConfig.getApiKey())
                .model("qwen-plus")
                .messages(Arrays.asList(systemMsg, userMsg))
                .resultFormat(GenerationParam.ResultFormat.MESSAGE)
                .build();

        GenerationResult result = gen.call(param);
        return result.getOutput().getChoices().get(0).getMessage().getContent();

    }

    public List<Dish> fetchDishes(RecommendationRequest recommendationRequest) {
        String flavor = recommendationRequest.getFlavor();
        Boolean isVegetarian = recommendationRequest.getIsVegetarian();
        List<String> keywords = recommendationRequest.getKeywords();
        return recommendationMapper.findRecommendedDishes(flavor,isVegetarian,keywords);

    }

    public RecommendationResponse generateTextWithDify(String prompt) throws Exception {
        /* -------- 0. 初始化 -------- */
        String apiKey = "app-mUoAQeiTgJDb3Zb7M6oUt0Ac";          // TODO 改成配置注入
        DifyApiClient client = new DifyApiClient(apiKey);

        ObjectMapper mapper = new ObjectMapper();

        /* -------- 1. 组装请求体 -------- */
        ObjectNode requestBody = mapper.createObjectNode();
        requestBody.put("user", "user-12345");
        requestBody.put("response_mode", "streaming");

        ObjectNode inputsNode = mapper.createObjectNode();
        inputsNode.put("query", prompt);
        requestBody.set("inputs", inputsNode);


        /* -------- 2. 调用 Dify -------- */
        String rawResponse = client.post("/workflows/run", requestBody.toString());

        /* -------- 3. 预处理：SSE or JSON -------- */
        JsonNode root;
        if (rawResponse.trim().startsWith("{")) {
            root = mapper.readTree(rawResponse);
        } else {
            root = null;
            String[] lines = rawResponse.split("\n");
            for (int i = lines.length - 1; i >= 0 && root == null; i--) {
                String line = lines[i].trim();
                if (line.startsWith("data:")) {
                    String jsonPart = line.substring(5).trim();
                    if (!"[DONE]".equals(jsonPart)) {
                        root = mapper.readTree(jsonPart);
                    }
                }
            }
            if (root == null) {
                throw new IllegalStateException("SSE 数据格式异常，未找到有效的 JSON 片段");
            }
        }

        System.out.println("Parsed JSON: " + root.toPrettyString());

        /* -------- 4. 找到 outputs 节点 -------- */
        JsonNode outputsNode = root.path("data").path("outputs");  // 新版 workflow
        if (outputsNode.isMissingNode()) {
            outputsNode = root.path("outputs");                    // 保底
        }

        /* -------- 5. 提取文本 -------- */
        String text = outputsNode.path("text").path("output").asText();
        if (text.isEmpty()) {                                      // 流式 / 旧字段
            text = root.path("answer").asText();
        }

        /* -------- 6. 提取菜品列表 -------- */
        List<Dish> dishes = new ArrayList<>();

        if (outputsNode.has("dishes")) {
            for (JsonNode item : outputsNode.path("dishes").path("output")) {
                // item.asText() 是一个形如 {"id":6,"title":"凉拌黄瓜", ...} 的字符串
                Dish dish = mapper.readValue(item.asText(), Dish.class);
                dishes.add(dish);
            }
        }
        /* -------- 7. 封装返回 -------- */
        RecommendationResponse result = new RecommendationResponse();
        result.setText(text);
        result.setDishes(dishes);

        System.out.println("Generated response: " + result);
        return result;
    }



}
