package cn.hit.bizadmindishnew.service;
import java.util.List;

import cn.hit.bizadmindishnew.entity.DishDescription;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import cn.hit.bizadmindishnew.dto.DishCreateRequest;
import cn.hit.bizadmindishnew.dto.DishUpdateRequest;
import cn.hit.bizadmindishnew.entity.Dish;
import cn.hit.bizadmindishnew.mapper.AdminDishMapper;

@Service
public class AdminDishService {
	@Autowired
	private AdminDishMapper mapper;

	public Dish getDish(long id) {
		return mapper.getDishById(id);
	}

	public List<Dish> getAllDishes() {
		return mapper.getAllDishes();
	}

	public Long addDish(DishCreateRequest dish) {
		Dish newDish = new Dish();
		newDish.setTitle(dish.getTitle());
		newDish.setDailyPrice(dish.getDailyPrice());
		newDish.setInventory(dish.getInventory());
		mapper.insertDishAndGetId(newDish); // 让MyBatis自动回填id
		Long newDishId = newDish.getId();   // 这里才是真实的主键ID

		DishDescription desc = new DishDescription();
		desc.setDishId(newDishId); // 必须设置
		mapper.insertDishDescription(desc);

		return newDishId;

	}

	public Dish updateDish(DishUpdateRequest dish) {
		Dish existingDish = mapper.getDishById(dish.getId());
		if (existingDish != null) {
			existingDish.setTitle(dish.getTitle());
			existingDish.setDailyPrice(dish.getDailyPrice());
			existingDish.setInventory(dish.getInventory());
			mapper.updateDishByEntity(existingDish);
		}
		return existingDish;
	}

	public boolean deleteDish(long id) {
		return mapper.deleteDish(id);
	}
}
