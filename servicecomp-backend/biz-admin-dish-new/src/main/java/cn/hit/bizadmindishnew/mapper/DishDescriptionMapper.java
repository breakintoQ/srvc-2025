package cn.hit.bizadmindishnew.mapper;

import cn.hit.bizadmindishnew.entity.DishDescription;
import cn.hit.bizadmindishnew.dto.DishDescriptionDTO;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DishDescriptionMapper {

    @Select("SELECT d.id, d.title, d.daily_price, d.inventory, " +
            "dd.description, dd.flavor, dd.is_vegetarian " +
            "FROM dishes d " +
            "LEFT JOIN dish_descriptions dd ON d.id = dd.dish_id")
    List<DishDescriptionDTO> findAll();

    @Select("SELECT d.id, d.title, d.daily_price, d.inventory, " +
            "dd.description, dd.flavor, dd.is_vegetarian " +
            "FROM dishes d " +
            "LEFT JOIN dish_descriptions dd ON d.id = dd.dish_id " +
            "WHERE d.id = #{id}")
    DishDescriptionDTO findById(Long id);

    @Insert("INSERT INTO dish_descriptions (dish_id, description, flavor, is_vegetarian) " +
            "VALUES (#{dishId}, #{description}, #{flavor}, #{isVegetarian})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(DishDescription dishDescription);

    @Update("UPDATE dish_descriptions SET " +
            "description = #{description}, " +
            "flavor = #{flavor}, " +
            "is_vegetarian = #{isVegetarian}, " +
            "updated_at = NOW() " +
            "WHERE dish_id = #{dishId}")
    int update(DishDescription dishDescription);

    @Delete("DELETE FROM dish_descriptions WHERE dish_id = #{dishId}")
    int delete(Long dishId);
}