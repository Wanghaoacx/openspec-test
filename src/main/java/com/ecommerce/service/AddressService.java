package com.ecommerce.service;

import com.ecommerce.model.dto.AddressRequest;
import com.ecommerce.model.entity.Address;

import java.util.List;

public interface AddressService {

    Address addAddress(Long userId, AddressRequest request);

    List<Address> getAddresses(Long userId);

    Address getAddressById(Long userId, Long addressId);

    Address updateAddress(Long userId, Long addressId, AddressRequest request);

    void deleteAddress(Long userId, Long addressId);

    void setDefaultAddress(Long userId, Long addressId);
}
