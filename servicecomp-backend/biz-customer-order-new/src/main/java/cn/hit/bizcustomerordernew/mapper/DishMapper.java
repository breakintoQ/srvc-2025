package cn.hit.bizcustomerordernew.mapper;

import cn.hit.bizcustomerordernew.entity.Dish;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;


@Mapper
public interface DishMapper {

    @Select("SELECT * FROM dishes")
    List<Dish> findAll();

    @Select("SELECT * FROM dishes WHERE id = #{id}")
    Dish findById(@Param("id") Long id);

    @Select("SELECT * FROM dishes WHERE title = #{title}")
    Dish findByTitle(@Param("title") String title);
}
