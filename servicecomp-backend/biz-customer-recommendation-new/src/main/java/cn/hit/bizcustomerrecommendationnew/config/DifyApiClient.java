package cn.hit.bizcustomerrecommendationnew.config;

import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.nio.charset.StandardCharsets;

/**
 * 轻量级 Dify API 客户端，所有网络 I/O 明确使用 UTF‑8 避免乱码
 */
public class DifyApiClient {

    private static final String API_BASE_URL = "http://717.cherr.cc:30080/v1";
    private final String apiKey;

    public DifyApiClient(String apiKey) {
        this.apiKey = apiKey;
    }

    /**
     * POST 请求工具方法（UTF‑8 全链路）
     * @param endpoint    形如 "/workflows/run"
     * @param requestBody JSON 字符串
     * @return            JSON 响应字符串
     */
    public String post(String endpoint, String requestBody) throws Exception {
        try (CloseableHttpClient httpClient = HttpClients.createDefault()) {

            HttpPost httpPost = new HttpPost(API_BASE_URL + endpoint);

            /* ---------- 1. Header ---------- */
            httpPost.setHeader("Authorization", "Bearer " + apiKey);
            httpPost.setHeader("Content-Type", "application/json; charset=UTF-8");

            /* ---------- 2. Body (UTF‑8) ---------- */
            StringEntity entity = new StringEntity(requestBody, StandardCharsets.UTF_8);
            httpPost.setEntity(entity);

            /* ---------- 3. Execute ---------- */
            try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
                HttpEntity respEntity = response.getEntity();
                // 显式用 UTF‑8 解析响应体
                return EntityUtils.toString(respEntity, StandardCharsets.UTF_8);
            }
        }
    }
}
