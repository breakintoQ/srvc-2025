package cn.hit.bizcustomerordernew.mapper;

import cn.hit.bizcustomerordernew.entity.OrderEntry;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface OrderEntryMapper {

    @Insert({
            "<script>",
            "INSERT INTO order_entries (order_id, dish_id, quantity, price) VALUES ",
            "<foreach collection='entries' item='entry' separator=','>",
            "(#{entry.orderId}, #{entry.dishId}, #{entry.quantity}, #{entry.price})",
            "</foreach>",
            "</script>"
    })
    void insertOrderEntries(@Param("entries") List<OrderEntry> entries);


    @Select("SELECT * FROM order_entries WHERE order_id = #{orderId}")
    List<OrderEntry> findByOrderId(@Param("orderId") Long orderId);
}
