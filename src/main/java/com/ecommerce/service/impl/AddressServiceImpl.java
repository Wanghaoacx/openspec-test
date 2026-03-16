package com.ecommerce.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.ecommerce.model.dto.AddressRequest;
import com.ecommerce.model.entity.Address;
import com.ecommerce.repository.AddressMapper;
import com.ecommerce.service.AddressService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressServiceImpl implements AddressService {

    private final AddressMapper addressMapper;

    @Override
    @Transactional
    public Address addAddress(Long userId, AddressRequest request) {
        if (Boolean.TRUE.equals(request.getIsDefault() == 1)) {
            clearDefaultAddress(userId);
        }

        Address address = new Address();
        address.setUserId(userId);
        address.setReceiverName(request.getReceiverName());
        address.setReceiverPhone(request.getReceiverPhone());
        address.setProvince(request.getProvince());
        address.setCity(request.getCity());
        address.setDistrict(request.getDistrict());
        address.setDetailAddress(request.getDetailAddress());
        address.setIsDefault(request.getIsDefault() != null ? request.getIsDefault() : 0);
        address.setCreateTime(LocalDateTime.now());
        address.setUpdateTime(LocalDateTime.now());

        addressMapper.insert(address);
        return address;
    }

    @Override
    public List<Address> getAddresses(Long userId) {
        LambdaQueryWrapper<Address> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Address::getUserId, userId);
        wrapper.orderByDesc(Address::getIsDefault);
        wrapper.orderByDesc(Address::getCreateTime);
        return addressMapper.selectList(wrapper);
    }

    @Override
    public Address getAddressById(Long userId, Long addressId) {
        LambdaQueryWrapper<Address> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Address::getUserId, userId);
        wrapper.eq(Address::getId, addressId);
        return addressMapper.selectOne(wrapper);
    }

    @Override
    @Transactional
    public Address updateAddress(Long userId, Long addressId, AddressRequest request) {
        Address address = getAddressById(userId, addressId);
        if (address == null) {
            throw new RuntimeException("地址不存在");
        }

        if (Boolean.TRUE.equals(request.getIsDefault() == 1)) {
            clearDefaultAddress(userId);
        }

        address.setReceiverName(request.getReceiverName());
        address.setReceiverPhone(request.getReceiverPhone());
        address.setProvince(request.getProvince());
        address.setCity(request.getCity());
        address.setDistrict(request.getDistrict());
        address.setDetailAddress(request.getDetailAddress());
        if (request.getIsDefault() != null) {
            address.setIsDefault(request.getIsDefault());
        }
        address.setUpdateTime(LocalDateTime.now());

        addressMapper.updateById(address);
        return address;
    }

    @Override
    public void deleteAddress(Long userId, Long addressId) {
        Address address = getAddressById(userId, addressId);
        if (address == null) {
            throw new RuntimeException("地址不存在");
        }
        addressMapper.deleteById(addressId);
    }

    @Override
    @Transactional
    public void setDefaultAddress(Long userId, Long addressId) {
        clearDefaultAddress(userId);

        LambdaUpdateWrapper<Address> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Address::getId, addressId);
        wrapper.eq(Address::getUserId, userId);
        wrapper.set(Address::getIsDefault, 1);
        wrapper.set(Address::getUpdateTime, LocalDateTime.now());
        addressMapper.update(null, wrapper);
    }

    private void clearDefaultAddress(Long userId) {
        LambdaUpdateWrapper<Address> wrapper = new LambdaUpdateWrapper<>();
        wrapper.eq(Address::getUserId, userId);
        wrapper.eq(Address::getIsDefault, 1);
        wrapper.set(Address::getIsDefault, 0);
        wrapper.set(Address::getUpdateTime, LocalDateTime.now());
        addressMapper.update(null, wrapper);
    }
}
