package cn.hit.bizcustomerordernew.controller;

import cn.hit.bizcustomerordernew.dto.OrderRequest;
import cn.hit.bizcustomerordernew.dto.OrderResponse;
import cn.hit.bizcustomerordernew.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class OrderController {

    @Autowired
    private OrderService orderService;

    // 用户提交订单
    @PostMapping("/orders")
    public Long submitOrder(
                            @RequestBody OrderRequest orderRequest) {
        System.out.println("submitOrder: " + orderRequest);
        return orderService.submitOrder(orderRequest);
    }


    // 用户查看自己的订单列表
    @GetMapping("/orders/byUserId/{userId}")
    public List<OrderResponse> getMyOrders(@PathVariable Long userId) {
        return orderService.getUserOrders(userId);
    }

    // 用户查看某个订单详情
    @GetMapping("/orders/byOrderId/{id}")
    public OrderResponse getOrderDetail(
            @PathVariable Long id) {
        return orderService.getOrderDetail( id);
    }
}
