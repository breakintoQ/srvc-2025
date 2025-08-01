package cn.hit.consumer.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import cn.hit.consumer.client.model.OrderResponse;

@FeignClient(name = "biz-admin-order-new")
public interface BizAdminOrderClient {
    
    @GetMapping("/admin/order/{id}")
    OrderResponse getOrderDetails(@PathVariable Long id);
    
    @GetMapping("/admin/order/all")
    List<OrderResponse> getAllOrders();
    
    @PostMapping("/admin/order/pay/{id}")
    Boolean payOrder(@PathVariable Long id);
} 