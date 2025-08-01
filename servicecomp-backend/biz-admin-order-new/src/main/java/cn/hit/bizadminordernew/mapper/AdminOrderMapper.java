package cn.hit.bizadminordernew.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import cn.hit.bizadminordernew.entity.Address;
import cn.hit.bizadminordernew.entity.Customer;
import cn.hit.bizadminordernew.entity.Order;
import cn.hit.bizadminordernew.entity.OrderEntry;

@Mapper
public interface AdminOrderMapper {
	@Select("SELECT * FROM addresses WHERE id = #{id}")
	Address getAddressById(Long id);

	@Select("SELECT * FROM customers WHERE id = #{id}")
	Customer getCustomerById(Long id);

	@Select("SELECT * FROM orders WHERE id = #{id}")
	Order getOrderById(Long id);

	@Select("SELECT * FROM orders ORDER BY created_at DESC")
	List<Order> getAllOrders();

	@Update("UPDATE orders SET is_paid = TRUE WHERE id = #{id}")
	boolean payOrder(Long id);

	@Select("SELECT * FROM order_entries WHERE order_id = #{orderId}")
	List<OrderEntry> getOrderEntriesByOrderId(Long orderId);

	@Select("""
			SELECT title FROM dishes
			WHERE id = (SELECT dish_id FROM order_entries WHERE id = #{entryId})
			""")
	String getDishTitleByEntryId(Long entryId);
}
