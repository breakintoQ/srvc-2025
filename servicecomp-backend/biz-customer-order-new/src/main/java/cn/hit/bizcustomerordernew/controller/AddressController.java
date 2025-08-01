package cn.hit.bizcustomerordernew.controller;

import cn.hit.bizcustomerordernew.dto.AddressRequest;
import cn.hit.bizcustomerordernew.entity.Address;
import cn.hit.bizcustomerordernew.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class AddressController {

    @Autowired
    private AddressService addressService;

    // 获取当前用户地址列表
    @GetMapping("/addresses/{userId}")
    public List<Address> getUserAddresses(@PathVariable Long userId) {
        return addressService.getUserAddresses(userId);
    }

    // 新增地址
    @PostMapping("/addresses")
    public void addAddress(
                           @RequestBody AddressRequest addressRequest) {
        System.out.println("addAddress: " + addressRequest);
        addressService.addAddress( addressRequest);
    }

    // 删除地址
    @DeleteMapping("/addresses/{id}")
    public void deleteAddress(@PathVariable Long id) {
        addressService.deleteAddress(id);
    }
}
