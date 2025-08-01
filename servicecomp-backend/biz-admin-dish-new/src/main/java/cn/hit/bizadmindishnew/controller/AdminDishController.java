package cn.hit.bizadmindishnew.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cn.hit.bizadmindishnew.dto.DishCreateRequest;
import cn.hit.bizadmindishnew.dto.DishUpdateRequest;
import cn.hit.bizadmindishnew.entity.Dish;
import cn.hit.bizadmindishnew.service.AdminDishService;

@CrossOrigin
@RestController
@RequestMapping("/admin/dish")
public class AdminDishController {
	@Autowired
	private AdminDishService service;

	@PostMapping("/add")
	public ResponseEntity<?> addDish(@RequestBody DishCreateRequest dish) {
		service.addDish(dish);
		return ResponseEntity.ok().body("Dish added successfully");
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getDish(@PathVariable long id) {
		Dish dish = service.getDish(id);
		if (dish != null) {
			return ResponseEntity.ok(dish);
		} else {
			return ResponseEntity.status(404).body("Dish not found");
		}
	}

	@GetMapping("/all")
	public ResponseEntity<?> getAllDishes() {
		return ResponseEntity.ok(service.getAllDishes());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteDish(@PathVariable long id) {
		if (service.deleteDish(id)) {
			return ResponseEntity.ok().body("Dish deleted successfully");
		} else {
			return ResponseEntity.status(404).body("Dish not found");
		}
	}

	@PostMapping("")
	public ResponseEntity<?> updateDish(@RequestBody DishUpdateRequest dish) {
		Dish existingDish = service.getDish(dish.getId());
		if (existingDish != null) {
			service.updateDish(dish);
			return ResponseEntity.ok().body("Dish updated successfully");
		} else {
			return ResponseEntity.status(404).body("Dish not found");
		}
	}
}
