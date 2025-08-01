package cn.hit.bizcustomerordernew.mapper;

import cn.hit.bizcustomerordernew.entity.Order;
import org.apache.ibatis.annotations.*;

import java.util.List;


@Mapper
public interface OrderMapper {

    @Insert("INSERT INTO orders (customer_id, address_id, is_paid, total_price) " +
            "VALUES (#{customerId},#{addressId},#{isPaid},#{totalPrice})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertOrder(Order order);

    @Select("SELECT o.*  FROM orders o WHERE customer_id = #{customerId}")
    List<Order> findByUserId(@Param("customerId") Long customerId);

    @Select("SELECT o.*  FROM orders o WHERE id = #{id}")
    Order findById(@Param("id") Long id);
}
