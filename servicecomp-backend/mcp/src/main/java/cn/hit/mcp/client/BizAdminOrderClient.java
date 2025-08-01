package cn.hit.mcp.client;

import java.util.List;

import cn.hit.mcp.client.model.OrderResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;



@FeignClient(name = "biz-admin-order-new")
public interface BizAdminOrderClient {
    
    @GetMapping("/admin/order/{id}")
    OrderResponse getOrderDetails(@PathVariable Long id);
    
    @GetMapping("/admin/order/all")
    List<OrderResponse> getAllOrders();
    
    @PostMapping("/admin/order/pay/{id}")
    Boolean payOrder(@PathVariable Long id);
} 