package com.ecommerce.controller;

import com.ecommerce.common.Result;
import com.ecommerce.model.dto.AddressRequest;
import com.ecommerce.model.entity.Address;
import com.ecommerce.service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/addresses")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @PostMapping
    public Result<Address> addAddress(@RequestHeader("X-User-Id") Long userId,
                                      @Valid @RequestBody AddressRequest request) {
        Address address = addressService.addAddress(userId, request);
        return Result.success(address);
    }

    @GetMapping
    public Result<List<Address>> getAddresses(@RequestHeader("X-User-Id") Long userId) {
        List<Address> addresses = addressService.getAddresses(userId);
        return Result.success(addresses);
    }

    @GetMapping("/{id}")
    public Result<Address> getAddressById(@RequestHeader("X-User-Id") Long userId,
                                           @PathVariable Long id) {
        Address address = addressService.getAddressById(userId, id);
        if (address == null) {
            return Result.error("地址不存在");
        }
        return Result.success(address);
    }

    @PutMapping("/{id}")
    public Result<Address> updateAddress(@RequestHeader("X-User-Id") Long userId,
                                          @PathVariable Long id,
                                          @Valid @RequestBody AddressRequest request) {
        Address address = addressService.updateAddress(userId, id, request);
        return Result.success(address);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteAddress(@RequestHeader("X-User-Id") Long userId,
                                     @PathVariable Long id) {
        addressService.deleteAddress(userId, id);
        return Result.success();
    }

    @PutMapping("/{id}/default")
    public Result<Void> setDefaultAddress(@RequestHeader("X-User-Id") Long userId,
                                           @PathVariable Long id) {
        addressService.setDefaultAddress(userId, id);
        return Result.success();
    }
}
