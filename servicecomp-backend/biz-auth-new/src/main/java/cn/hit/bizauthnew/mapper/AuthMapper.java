package cn.hit.bizauthnew.mapper;

import cn.hit.bizauthnew.entity.Administrator;
import cn.hit.bizauthnew.entity.Customer;
import cn.hit.bizauthnew.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AuthMapper {

    @Select("SELECT * FROM users WHERE username = #{username}")
    User findByUsername(String username);

    @Insert("INSERT INTO users (username, password, nickname, permission_level) " +
            "VALUES (#{username}, #{password},  #{nickname}, #{permissionLevel})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertUser(User user);

    @Insert("INSERT INTO customers (user_id) " +
            "VALUES (#{userId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertCustomer(Customer customer);

    @Insert("INSERT INTO administrators (user_id) " +
            "VALUES (#{userId})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    void insertAdministrator(Administrator administrator);
}