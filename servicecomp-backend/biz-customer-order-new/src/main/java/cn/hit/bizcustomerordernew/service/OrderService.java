package cn.hit.bizcustomerordernew.service;

import cn.hit.bizcustomerordernew.dto.OrderEntryRequest;
import cn.hit.bizcustomerordernew.dto.OrderEntryResponse;
import cn.hit.bizcustomerordernew.dto.OrderRequest;
import cn.hit.bizcustomerordernew.dto.OrderResponse;
import cn.hit.bizcustomerordernew.entity.Dish;
import cn.hit.bizcustomerordernew.entity.Order;
import cn.hit.bizcustomerordernew.entity.OrderEntry;
import cn.hit.bizcustomerordernew.mapper.DishMapper;
import cn.hit.bizcustomerordernew.mapper.OrderEntryMapper;
import cn.hit.bizcustomerordernew.mapper.OrderMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;


@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private OrderEntryMapper orderEntryMapper;

    @Autowired
    private DishMapper dishMapper;

    /**
     * 用户提交订单
     */
    public Long submitOrder( OrderRequest orderRequest) {
        Long customerId = orderRequest.getCustomerId();
        List<OrderEntry> orderEntrys = new ArrayList<>();
        BigDecimal totalPrice = BigDecimal.ZERO;

        for (OrderEntryRequest req : orderRequest.getDishes()) {
            Dish dish = dishMapper.findById(req.getDishId());
            if (dish == null || dish.getInventory() < req.getQuantity()) {
                throw new RuntimeException("菜品不存在或库存不足：" + req.getDishId());
            }

            BigDecimal price = BigDecimal.valueOf(dish.getDailyPrice())
                    .multiply(BigDecimal.valueOf(req.getQuantity()));
            totalPrice = totalPrice.add(price);

            OrderEntry entry = new OrderEntry();
            entry.setDishId(req.getDishId());
            entry.setQuantity(req.getQuantity());
            entry.setPrice(price);
            orderEntrys.add(entry);
        }


        Order order = new Order();
        order.setAddressId(orderRequest.getAddressId());
        order.setCustomerId(customerId);
        order.setIsPaid(Boolean.FALSE);
        order.setTotalPrice(totalPrice);
        orderMapper.insertOrder(order);

        for (OrderEntry entry : orderEntrys) {
            entry.setOrderId(order.getId());
        }
        orderEntryMapper.insertOrderEntries(orderEntrys);

        return order.getId();
    }

    public List<OrderResponse> getUserOrders(Long customerId) {
        List<Order> orders = orderMapper.findByUserId(customerId);
        List<OrderResponse> result = new ArrayList<>();

        for (Order order : orders) {
            List<OrderEntry> entries = orderEntryMapper.findByOrderId(order.getId());

            List<OrderEntryResponse> items = new ArrayList<>();

            for (OrderEntry entry : entries) {
                OrderEntryResponse item = new OrderEntryResponse();
                item.setOrderEntryId(entry.getId());
                item.setDishTitle(dishMapper.findById(entry.getDishId()).getTitle());
                item.setQuantity(entry.getQuantity());
                item.setPrice(entry.getPrice());
                items.add(item);

                System.out.println("OrderEntryResponse: " + items);
            }

            OrderResponse dto = new OrderResponse();
            dto.setCreatedAt(order.getCreatedAt());
            dto.setId(order.getId());
            dto.setIsPaid(order.getIsPaid());
            dto.setTotalPrice(order.getTotalPrice());
            dto.setItems(items);


            result.add(dto);
        }

        return result;
    }

    public OrderResponse getOrderDetail(Long orderId) {
        Order order = orderMapper.findById(orderId);


        List<OrderEntry> entries = orderEntryMapper.findByOrderId(orderId);

        List<OrderEntryResponse> items = new ArrayList<>();
        for (OrderEntry entry : entries) {
            OrderEntryResponse item = new OrderEntryResponse();
            item.setOrderEntryId(entry.getId());
            item.setDishTitle(dishMapper.findById(entry.getDishId()).getTitle());
            item.setQuantity(entry.getQuantity());
            item.setPrice(entry.getPrice());
            items.add(item);
        }

        OrderResponse dto = new OrderResponse();
        dto.setCreatedAt(order.getCreatedAt());
        dto.setId(order.getId());
        dto.setIsPaid(order.getIsPaid());
        dto.setTotalPrice(order.getTotalPrice());
        dto.setItems(items);

        return dto;
    }
}
