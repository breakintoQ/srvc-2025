package cn.hit.bizcustomerordernew.mapper;

import cn.hit.bizcustomerordernew.entity.Address;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface AddressMapper {

    @Select("SELECT * FROM addresses WHERE customer_id = #{customerId}")
    List<Address> findByUserId(@Param("customerId") Long customerId);

    @Insert("INSERT INTO addresses (customer_id, recipient_name, detailed_address, phone) " +
            "VALUES (#{customerId}, #{recipientName}, #{detailedAddress}, #{phone})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insert(Address address);

    @Delete("DELETE FROM addresses WHERE id = #{id} ")
    void deleteByIdAndUserId(@Param("id") Long id);
}
