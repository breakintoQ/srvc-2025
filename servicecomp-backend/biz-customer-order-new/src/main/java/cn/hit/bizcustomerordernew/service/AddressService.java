package cn.hit.bizcustomerordernew.service;

import cn.hit.bizcustomerordernew.dto.AddressRequest;
import cn.hit.bizcustomerordernew.entity.Address;
import cn.hit.bizcustomerordernew.mapper.AddressMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressService {

    @Autowired
    private AddressMapper addressMapper;

    public List<Address> getUserAddresses(Long userId) {
        return addressMapper.findByUserId(userId);
    }

    public void addAddress(AddressRequest addressRequest) {
        Long customerId = addressRequest.getCustomerId();
        Address address = new Address();
        address.setCustomerId(customerId);
        address.setRecipientName(addressRequest.getRecipientName());
        address.setDetailedAddress(addressRequest.getDetailedAddress());
        address.setPhone(addressRequest.getPhone());
        addressMapper.insert(address);
    }

    public void deleteAddress(Long addressId) {
        addressMapper.deleteByIdAndUserId(addressId);
    }
}
