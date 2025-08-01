package cn.hit.bizadmindishnew.mapper;

import java.util.List;

import cn.hit.bizadmindishnew.entity.DishDescription;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import cn.hit.bizadmindishnew.entity.Dish;

@Mapper
public interface AdminDishMapper {
	// -- 菜品表
	// CREATE TABLE dishes (
	//                         id SERIAL PRIMARY KEY,
	//                         title VARCHAR(100) NOT NULL,
	//                         daily_price DECIMAL(10, 2) NOT NULL,
	//                         inventory INTEGER NOT NULL DEFAULT 0,
	//                         created_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW(),
	//                         updated_at TIMESTAMP WITH TIME ZONE NOT NULL DEFAULT NOW()
	// );

	@Insert("INSERT INTO dishes (title, daily_price, inventory) VALUES (#{title}, #{dailyPrice}, #{inventory})")
	boolean createNewDishByVariables(String title, double dailyPrice, int inventory);

	@Insert("INSERT INTO dishes (title, daily_price, inventory) VALUES (#{title}, #{dailyPrice}, #{inventory})")
	boolean createNewDishByEntity(Dish dish);

	@Options(useGeneratedKeys = true, keyProperty = "id")
	@Insert("INSERT INTO dishes (title, daily_price, inventory) VALUES (#{title}, #{dailyPrice}, #{inventory})")
	long createDishAndGetId(String title, double dailyPrice, int inventory);

	@Options(useGeneratedKeys = true, keyProperty = "id")
	@Insert("INSERT INTO dishes (title, daily_price, inventory) VALUES (#{title}, #{dailyPrice}, #{inventory})")
	long insertDishAndGetId(Dish dish);

	@Options(useGeneratedKeys = true, keyProperty = "id")
	@Insert("INSERT INTO dish_descriptions (dish_id, description, flavor, is_vegetarian) " +
			"VALUES (#{dishId}, NULL, NULL, NULL)")
	boolean insertDishDescription(DishDescription desc);


	@Select("SELECT * FROM dishes WHERE id = #{id}")
	Dish getDishById(long id);

	@Select("SELECT * FROM dishes")
	List<Dish> getAllDishes();

	@Select("SELECT * FROM dishes WHERE title = #{title}")
	List<Dish> getDishesByTitle(String title);

	@Select("SELECT * FROM dishes WHERE daily_price BETWEEN #{minPrice} AND #{maxPrice}")
	List<Dish> getDishesByPriceRange(int minPrice, int maxPrice);

	@Select("SELECT * FROM dishes WHERE inventory > 0")
	List<Dish> getAvailableDishes();

	@Select("SELECT inventory FROM dishes WHERE id = #{id}")
	int getDishInventory(long id);

	@Select("SELECT daily_price FROM dishes WHERE id = #{id}")
	int getDishPrice(long id);

	@Update("UPDATE dishes SET title = #{title}, daily_price = #{dailyPrice}, inventory = #{inventory}, updated_at = NOW() WHERE id = #{id}")
	boolean updateDishByVariables(long id, String title, double dailyPrice, int inventory);

	@Update("UPDATE dishes SET title = #{title}, daily_price = #{dailyPrice}, inventory = #{inventory}, updated_at = NOW() WHERE id = #{id}")
	boolean updateDishByEntity(Dish dish);

	@Delete("DELETE FROM dishes WHERE id = #{id}")
	boolean deleteDish(long id);

	@Delete("DELETE FROM dishes WHERE title = #{title}")
	boolean deleteDishByTitle(String title);
}
