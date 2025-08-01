package cn.hit.consumer.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import cn.hit.consumer.client.model.DishCreateRequest;
import cn.hit.consumer.client.model.DishUpdateRequest;
import cn.hit.consumer.client.model.Dish;
import cn.hit.consumer.client.model.DishDescriptionDTO;

import java.util.List;

@FeignClient(name = "biz-admin-dish-new")
public interface BizAdminDishClient {
    
    @PostMapping("/admin/dish/add")
    void addDish(@RequestBody DishCreateRequest dish);
    
    @GetMapping("/admin/dish/{id}")
    Dish getDish(@PathVariable long id);
    
    @GetMapping("/admin/dish/all")
    List<Dish> getAllDishes();
    
    @DeleteMapping("/admin/dish/{id}")
    void deleteDish(@PathVariable long id);
    
    @PostMapping("/admin/dish")
    void updateDish(@RequestBody DishUpdateRequest dish);

    @GetMapping("/admin/descriptions")
    ResponseEntity<List<DishDescriptionDTO>> getAllDescriptions();

    @GetMapping("/admin/descriptions/{id}")
    ResponseEntity<DishDescriptionDTO> getDescriptionById(@PathVariable Long id);

    @PutMapping("/admin/descriptions/{id}")
    ResponseEntity<DishDescriptionDTO> updateDescription(@PathVariable Long id, @RequestBody DishDescriptionDTO description);

    }
