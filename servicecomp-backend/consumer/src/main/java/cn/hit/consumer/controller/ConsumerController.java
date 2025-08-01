package cn.hit.consumer.controller;


import cn.hit.consumer.client.BizClient;
import cn.hit.consumer.client.BizCustomerCommentClient;
import cn.hit.consumer.client.BizCustomerOrderClient;
import cn.hit.consumer.client.BizCustomerRecommendationClient;
import cn.hit.consumer.client.BizAdminOrderClient;
import cn.hit.consumer.client.BizAdminDishClient;
import cn.hit.consumer.client.BizAdminCommentClient;
import cn.hit.consumer.client.model.*;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.loadbalancer.LoadBalancerClient;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@Slf4j
@RestController
@RefreshScope
@RequestMapping("/")
public class ConsumerController {

    @Value("${delaytime}")
    private Integer delaytime;

    @Autowired
    private RestTemplate restTemplate;

    @Resource
    private BizClient bizClient;

    @Resource
    private BizCustomerCommentClient bizCustomerCommentClient;

    @Resource
    private BizCustomerOrderClient bizCustomerOrderClient;

    @Resource
    private BizCustomerRecommendationClient bizCustomerRecommendationClient;
    
    @Resource
    private BizAdminOrderClient bizAdminOrderClient;
    
    @Resource
    private BizAdminDishClient bizAdminDishClient;
    
    @Resource
    private BizAdminCommentClient bizAdminCommentClient;

    @Autowired
    private LoadBalancerClient loadBalancerClient;

    @Value("${spring.application.name}")
    private String appName;

    @GetMapping("/username")
    public Object getUserInfo(@RequestParam String username) throws InterruptedException {

        Thread.sleep(delaytime);
        return bizClient.getInfo(username);
    }
    
    // =================== 评价相关接口 ===================
    
    /**
     * 用户提交评价
     */
    @PostMapping("/reviews")
    public void submitComment(@RequestBody CommentRequest commentRequest) {
        bizCustomerCommentClient.submitComment(commentRequest);
    }
    
    /**
     * 查看菜品的评价列表
     */
    @GetMapping("/dishes/{id}/reviews")
    public CommentResponse getDishComments(@PathVariable Long id) {
        return bizCustomerCommentClient.getDishComments(id);
    }
    
    // =================== 订单相关接口 ===================
    
    /**
     * 获取用户地址列表
     */
    @GetMapping("/addresses/{userId}")
    public List<Address> getUserAddresses(@PathVariable Long userId) {
        return bizCustomerOrderClient.getUserAddresses(userId);
    }
    
    /**
     * 添加用户地址
     */
    @PostMapping("/addresses")
    public void addAddress(@RequestBody AddressRequest addressRequest) {
        bizCustomerOrderClient.addAddress(addressRequest);
    }
    
    /**
     * 删除用户地址
     */
    @DeleteMapping("/addresses/{id}")
    public void deleteAddress(@PathVariable Long id) {
        bizCustomerOrderClient.deleteAddress(id);
    }
    
    /**
     * 获取所有菜品列表
     */
    @GetMapping("/dishes")
    public List<Dish> getAllDishes() {
        return bizCustomerOrderClient.getAllDishes();
    }
    
    /**
     * 根据ID获取菜品
     */
    @GetMapping("/dishes/{id}")
    public Dish getDishById(@PathVariable Long id) {
        return bizCustomerOrderClient.getDishById(id);
    }


    /**
     * 按菜名获取菜品
     */
    @GetMapping("/dishes/title")
    public Dish getAdminDishByTitle(@RequestBody TitleRequest title) {
        return bizCustomerOrderClient.getDishByTitle(title);
    }

    /**
     * 提交订单
     */
    @PostMapping("/orders")
    public Long submitOrder(@RequestBody OrderRequest orderRequest) {
        return bizCustomerOrderClient.submitOrder(orderRequest);
    }
    
    /**
     * 查看用户订单列表
     */
    @GetMapping("/orders/user/{userId}")
    public List<OrderResponse> getMyOrders(@PathVariable Long userId) {
        return bizCustomerOrderClient.getMyOrders(userId);
    }
    
    /**
     * 查看订单详情
     */
    @GetMapping("/orders/{id}")
    public OrderResponse getOrderDetail(@PathVariable Long id) {
        return bizCustomerOrderClient.getOrderDetail(id);
    }
    
    // =================== 推荐相关接口 ===================
    
    /**
     * 获取AI菜品推荐
     */
    @PostMapping("/recommendations")
    public List<Dish> getRecommendations(@RequestBody AIRequest aiRequest) {
        return bizCustomerRecommendationClient.fetchJson(aiRequest);
    }

    /**
     * 获取AI推荐文本
     */
    @PostMapping("/recommendations/ask")
    public RecommendationResponse askQwen(@RequestBody AIRequest aiRequest) throws Exception {
        return bizCustomerRecommendationClient.askQwen(aiRequest);
    }


    // =================== 管理员订单相关接口 ===================
    
    /**
     * 获取订单详情
     */
    @GetMapping("/admin/order/{id}")
    public OrderResponse getAdminOrderDetails(@PathVariable Long id) {
        return bizAdminOrderClient.getOrderDetails(id);
    }
    
    /**
     * 获取所有订单
     */
    @GetMapping("/admin/order/all")
    public List<OrderResponse> getAllAdminOrders() {
        return bizAdminOrderClient.getAllOrders();
    }
    
    /**
     * 支付订单
     */
    @PostMapping("/admin/order/pay/{id}")
    public Boolean payAdminOrder(@PathVariable Long id) {
        return bizAdminOrderClient.payOrder(id);
    }
    
    // =================== 管理员菜品相关接口 ===================
    
    /**
     * 添加菜品
     */
    @PostMapping("/admin/dish/add")
    public void addAdminDish(@RequestBody DishCreateRequest dish) {
        bizAdminDishClient.addDish(dish);
    }
    
    /**
     * 获取菜品详情
     */
    @GetMapping("/admin/dish/{id}")
    public Dish getAdminDish(@PathVariable long id) {
        return bizAdminDishClient.getDish(id);
    }



    /**
     * 获取所有菜品
     */
    @GetMapping("/admin/dish/all")
    public List<Dish> getAllAdminDishes() {
        return bizAdminDishClient.getAllDishes();
    }
    
    /**
     * 删除菜品
     */
    @DeleteMapping("/admin/dish/{id}")
    public void deleteAdminDish(@PathVariable long id) {
        bizAdminDishClient.deleteDish(id);
    }
    
    /**
     * 更新菜品
     */
    @PostMapping("/admin/dish")
    public void updateAdminDish(@RequestBody DishUpdateRequest dish) {
        bizAdminDishClient.updateDish(dish);
    }
    
    // =================== 管理员评论相关接口 ===================
    
    /**
     * 获取评论详情
     */
    @GetMapping("/admin/comment/{id}")
    public Comment getAdminCommentById(@PathVariable Long id) {
        return bizAdminCommentClient.getCommentById(id);
    }
    
    /**
     * 获取所有评论
     */
    @GetMapping("/admin/comment/all")
    public List<Comment> getAllAdminComments() {
        return bizAdminCommentClient.getAllComments();
    }
    
    /**
     * 删除评论
     */
    @DeleteMapping("/admin/comment/{id}")
    public void deleteAdminCommentById(@PathVariable Long id) {
        bizAdminCommentClient.deleteCommentById(id);
    }
    
    /**
     * 获取菜品评论
     */
    @GetMapping("/admin/comment/dish/{dishId}")
    public List<Comment> getAdminCommentByDishId(@PathVariable Long dishId) {
        return bizAdminCommentClient.getCommentByDishId(dishId);
    }

    /**
     * 获取菜品描述列表
     */
    @GetMapping("/admin/descriptions")
    public ResponseEntity<List<DishDescriptionDTO>> getAllDescriptions() {
        return bizAdminDishClient.getAllDescriptions();
    }

    /**
     * 获取菜品描述详情
     */
    @GetMapping("/admin/descriptions/{id}")
    public ResponseEntity<DishDescriptionDTO> getDescriptionById(@PathVariable Long id) {
        return bizAdminDishClient.getDescriptionById(id);
    }

    /**
     * 更新菜品描述
     */

    @PutMapping("/admin/descriptions/{id}")
    public ResponseEntity<DishDescriptionDTO> updateDescription(
            @PathVariable Long id,
            @RequestBody DishDescriptionDTO description) {
        return bizAdminDishClient.updateDescription(id, description);
    }


}