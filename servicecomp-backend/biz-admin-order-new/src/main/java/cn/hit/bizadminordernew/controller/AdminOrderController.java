package cn.hit.bizadminordernew.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cn.hit.bizadminordernew.dto.OrderResponse;
import cn.hit.bizadminordernew.service.AdminOrderService;

@CrossOrigin
@RestController
@RequestMapping("/admin/order")
public class AdminOrderController {
	@Autowired private AdminOrderService service;

	@GetMapping("/{id}")
	ResponseEntity<?> getOrderDetails(@PathVariable Long id) {
		OrderResponse orderResponse = service.getOrderDetails(id);
		if (orderResponse == null) {
			return ResponseEntity.notFound().build(); // or throw an exception
		}
		return ResponseEntity.ok(orderResponse);
	}

	@GetMapping("/all")
	ResponseEntity<?> getAllOrders() {
		List<OrderResponse> orderResponses = service.getAllOrders();
		return ResponseEntity.ok(orderResponses);
	}

	@PostMapping("/pay/{id}")
	ResponseEntity<?> payOrder(@PathVariable Long id) {
		Boolean paymentResult = service.payOrder(id);
		if (paymentResult == null) {
			return ResponseEntity.notFound().build();
		}

		if (!paymentResult) {
			return ResponseEntity.badRequest().body("Payment failed");
		}

		return ResponseEntity.ok("Payment successful for order ID: " + id);
	}
}
