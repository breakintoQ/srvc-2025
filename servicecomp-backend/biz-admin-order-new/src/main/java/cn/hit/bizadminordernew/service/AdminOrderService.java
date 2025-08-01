package cn.hit.bizadminordernew.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cn.hit.bizadminordernew.dto.OrderEntryResponse;
import cn.hit.bizadminordernew.dto.OrderResponse;
import cn.hit.bizadminordernew.entity.Address;
import cn.hit.bizadminordernew.entity.Customer;
import cn.hit.bizadminordernew.entity.Order;
import cn.hit.bizadminordernew.entity.OrderEntry;
import cn.hit.bizadminordernew.mapper.AdminOrderMapper;

@Service
public class AdminOrderService {
	@Autowired
	private AdminOrderMapper mapper;

	public OrderResponse getOrderDetails(Long orderId) {
		Order order = mapper.getOrderById(orderId);
		if (order == null) {
			return null; // or throw an exception
		}
		OrderResponse resp = new OrderResponse();

		Address address = mapper.getAddressById(order.getAddressId());
		Customer customer = mapper.getCustomerById(order.getCustomerId());
		List<OrderEntry> entries = mapper.getOrderEntriesByOrderId(order.getId());
		List<OrderEntryResponse> entryResponses = new ArrayList<OrderEntryResponse>();

		for (OrderEntry entry : entries) {
			OrderEntryResponse entryResp = new OrderEntryResponse();
			entryResp.setOrderEntryId(entry.getId());
			entryResp.setDishTitle(mapper.getDishTitleByEntryId(entry.getId()));
			entryResp.setQuantity(entry.getQuantity());
			entryResp.setPrice(entry.getPrice());
			entryResponses.add(entryResp);
		}
		
		resp.setId(order.getId());
		resp.setAddressId(order.getAddressId());
		resp.setCustomerId(order.getCustomerId());
		resp.setIsPaid(order.isPaid());
		resp.setTotalPrice(order.getTotalPrice());
		resp.setCreatedAt(order.getCreatedAt());
		resp.setUpdatedAt(order.getUpdatedAt());
		resp.setAddress(address);
		resp.setCustomer(customer);
		resp.setItems(entryResponses);
		return resp;
	}

	public List<OrderResponse> getAllOrders() {
		List<Order> orders = mapper.getAllOrders();
		return orders.stream().map(order -> {
			OrderResponse resp = new OrderResponse();
			Address address = mapper.getAddressById(order.getAddressId());
			Customer customer = mapper.getCustomerById(order.getCustomerId());
			List<OrderEntry> entries = mapper.getOrderEntriesByOrderId(order.getId());
			List<OrderEntryResponse> entryResponses = new ArrayList<OrderEntryResponse>();

			for (OrderEntry entry : entries) {
				OrderEntryResponse entryResp = new OrderEntryResponse();
				entryResp.setOrderEntryId(entry.getId());
				entryResp.setDishTitle(mapper.getDishTitleByEntryId(entry.getId()));
				entryResp.setQuantity(entry.getQuantity());
				entryResp.setPrice(entry.getPrice());
				entryResponses.add(entryResp);
			}

			resp.setId(order.getId());
			resp.setAddressId(order.getAddressId());
			resp.setCustomerId(order.getCustomerId());
			resp.setIsPaid(order.isPaid());
			resp.setTotalPrice(order.getTotalPrice());
			resp.setCreatedAt(order.getCreatedAt());
			resp.setUpdatedAt(order.getUpdatedAt());
			resp.setAddress(address);
			resp.setCustomer(customer);
			resp.setItems(entryResponses);
			return resp;
		}).collect(Collectors.toList());
	}

	public Boolean payOrder(Long orderId) {
		Order order = mapper.getOrderById(orderId);
		if (order == null) {
			return null;
		}

		if (order.isPaid()) {
			return false; // Order already paid
		}

		mapper.payOrder(orderId);
		return true; // Payment successful
	}
}
