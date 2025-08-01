package cn.hit.mcp.service;


import cn.hit.mcp.client.BizAdminDishClient;
import cn.hit.mcp.client.BizAdminOrderClient;
import cn.hit.mcp.client.BizCustomerOrderClient;
import cn.hit.mcp.client.BizAdminCommentClient;
import cn.hit.mcp.client.model.DishCreateRequest;
import cn.hit.mcp.client.model.DishDescriptionDTO;
import cn.hit.mcp.client.model.DishUpdateRequest;
import jakarta.annotation.Resource;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Service
public class AiService {

    @Resource
    private BizAdminDishClient bizAdminDishClient;

    @Resource
    private BizAdminOrderClient bizAdminOrderClient;

    @Resource
    private BizCustomerOrderClient bizCustomerOrderClient;

    @Resource
    private BizAdminCommentClient bizAdminCommentClient;

    @Tool(description = "查询餐厅所有的菜品及其价格与库存，可生成库存报表，价格报表")
    public String dishSearch() {
            return bizAdminDishClient.getAllDishes().toString();
    }

    @Tool(description = "查询餐厅的全部订单，可生产营业额报表，营业占比报表")
    public String orderSearch() { return bizAdminOrderClient.getAllOrders().toString(); }
    
    @Tool(description = "新增菜品")
    public String addDish(@ToolParam(description = "菜品名称") String title,
                         @ToolParam(description = "每日价格") Double dailyPrice,
                         @ToolParam(description = "库存量") Integer inventory) {
        DishCreateRequest req = new DishCreateRequest();
        req.setTitle(title);
        req.setDailyPrice(dailyPrice);
        req.setInventory(inventory);
        bizAdminDishClient.addDish(req);
        return "新增菜品成功";
    }

    @Tool(description = "查询单个菜品")
    public String getDish(@ToolParam(description = "菜品ID") long id) {
        return bizAdminDishClient.getDish(id).toString();
    }

    @Tool(description = "查询所有菜品")
    public String getAllDishes() {
        return bizAdminDishClient.getAllDishes().toString();
    }

    @Tool(description = "删除菜品")
    public String deleteDish(@ToolParam(description = "菜品ID") long id) {
        bizAdminDishClient.deleteDish(id);
        return "删除菜品成功";
    }

    @Tool(description = "更新菜品")
    public String updateDish(@ToolParam(description = "菜品ID") Long id,
                             @ToolParam(description = "菜品名称") String title,
                             @ToolParam(description = "每日价格") Double dailyPrice,
                             @ToolParam(description = "库存量") Integer inventory) {
        DishUpdateRequest req = new DishUpdateRequest();
        req.setId(id);
        req.setTitle(title);
        req.setDailyPrice(dailyPrice);
        req.setInventory(inventory);
        bizAdminDishClient.updateDish(req);
        return "更新菜品成功";
    }

    @Tool(description = "查询所有菜品描述")
    public String getAllDescriptions() {
        return bizAdminDishClient.getAllDescriptions().getBody().toString();
    }

    @Tool(description = "查询单个菜品描述")
    public String getDescriptionById(@ToolParam(description = "菜品ID") Long id) {
        return bizAdminDishClient.getDescriptionById(id).getBody().toString();
    }

    @Tool(description = "更新菜品描述")
    public String updateDescription(@ToolParam(description = "菜品ID") Long id,
                                    @ToolParam(description = "菜品名称") String title,
                                    @ToolParam(description = "每日价格") Double dailyPrice,
                                    @ToolParam(description = "库存量") Integer inventory,
                                    @ToolParam(description = "菜品描述") String description,
                                    @ToolParam(description = "口味") String flavor,
                                    @ToolParam(description = "是否为素食") Boolean isVegetarian) {
        DishDescriptionDTO dto = new DishDescriptionDTO();
        dto.setId(id);
        dto.setTitle(title);
        dto.setDailyPrice(java.math.BigDecimal.valueOf(dailyPrice));
        dto.setInventory(inventory);
        dto.setDescription(description);
        dto.setFlavor(flavor);
        dto.setIsVegetarian(isVegetarian);
        return bizAdminDishClient.updateDescription(id, dto).getBody().toString();
    }

    @Tool(description = "查询单个订单")
    public String getOrderDetails(@ToolParam(description = "订单ID") Long id) {
        return bizAdminOrderClient.getOrderDetails(id).toString();
    }

    @Tool(description = "查询所有订单")
    public String getAllOrders() {
        return bizAdminOrderClient.getAllOrders().toString();
    }

    @Tool(description = "支付订单")
    public String payOrder(@ToolParam(description = "订单ID") Long id) {
        return bizAdminOrderClient.payOrder(id) ? "支付成功" : "支付失败";
    }

    @Tool(description = "查询用户的订单列表")
    public String getUserOrders(Long userId) {
        return bizCustomerOrderClient.getMyOrders(userId).toString();
    }

    @Tool(description = "查询订单详情")
    public String getOrderDetail(Long id) {
        return bizCustomerOrderClient.getOrderDetail(id).toString();
    }

    @Tool(description = "根据评论ID查询评论")
    public String getCommentById(@ToolParam(description = "评论ID") Long id) {
        return bizAdminCommentClient.getCommentById(id).toString();
    }

    @Tool(description = "查询所有评论")
    public String getAllComments() {
        return bizAdminCommentClient.getAllComments().toString();
    }

    @Tool(description = "根据评论ID删除评论")
    public String deleteCommentById(@ToolParam(description = "评论ID") Long id) {
        bizAdminCommentClient.deleteCommentById(id);
        return "删除评论成功";
    }

    @Tool(description = "根据菜品ID查询评论")
    public String getCommentByDishId(@ToolParam(description = "菜品ID") Long dishId) {
        return bizAdminCommentClient.getCommentByDishId(dishId).toString();
    }
}
