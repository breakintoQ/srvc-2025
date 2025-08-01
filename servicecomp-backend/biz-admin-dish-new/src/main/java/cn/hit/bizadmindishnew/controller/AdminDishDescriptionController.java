package cn.hit.bizadmindishnew.controller;

import cn.hit.bizadmindishnew.dto.DishDescriptionDTO;
import cn.hit.bizadmindishnew.entity.DishDescription;
import cn.hit.bizadmindishnew.service.DishDescriptionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminDishDescriptionController {

    @Autowired
    private DishDescriptionService dishDescriptionService;

    @GetMapping("/descriptions")
    public ResponseEntity<List<DishDescriptionDTO>> getAllDescriptions() {
        return ResponseEntity.ok(dishDescriptionService.findAll());
    }

    @GetMapping("/descriptions/{id}")
    public ResponseEntity<DishDescriptionDTO> getDescriptionById(@PathVariable Long id) {
        DishDescriptionDTO description = dishDescriptionService.findById(id);
        return description != null ? ResponseEntity.ok(description) : ResponseEntity.notFound().build();
    }

    @PostMapping("/descriptions")
    public ResponseEntity<DishDescriptionDTO> createDescription(@RequestBody DishDescription dishDescription) {
        return ResponseEntity.ok(dishDescriptionService.create(dishDescription));
    }

    @PutMapping("/descriptions/{id}")
    public ResponseEntity<DishDescriptionDTO> updateDescription(
            @PathVariable Long id,
            @RequestBody DishDescription dishDescription) {
        dishDescription.setDishId(id);
        return ResponseEntity.ok(dishDescriptionService.update(dishDescription));
    }

    @DeleteMapping("/descriptions/{id}")
    public ResponseEntity<Void> deleteDescription(@PathVariable Long id) {
        dishDescriptionService.delete(id);
        return ResponseEntity.ok().build();
    }
}
