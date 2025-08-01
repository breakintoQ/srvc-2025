package cn.hit.bizcustomerrecommendationnew.mapper;

import cn.hit.bizcustomerrecommendationnew.entity.Dish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface RecommendationMapper {

    @Select({
            "<script>",
            "SELECT d.* FROM dishes d",
            "JOIN dish_descriptions dd ON d.id = dd.dish_id",
            "WHERE 1=1",
            "<if test='flavor != null'>",
            "AND dd.flavor LIKE CONCAT('%', #{flavor}, '%')",
            "</if>",
            "<if test='isVegetarian != null'>",
            "AND dd.is_vegetarian = #{isVegetarian}",
            "</if>",
            "<if test='keywords != null and keywords.size() > 0'>",
            "AND (",
            "<foreach item='kw' collection='keywords' separator=' OR '>",
            "dd.description LIKE CONCAT('%', #{kw}, '%') OR d.title LIKE CONCAT('%', #{kw}, '%')",
            "</foreach>",
            ")",
            "</if>",
            "</script>"
    })
    List<Dish> findRecommendedDishes(@Param("flavor") String flavor,
                                     @Param("isVegetarian") Boolean isVegetarian,
                                     @Param("keywords") List<String> keywords);
}
