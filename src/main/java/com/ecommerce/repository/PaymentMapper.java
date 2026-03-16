package com.ecommerce.repository;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.ecommerce.model.entity.Payment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface PaymentMapper extends BaseMapper<Payment> {

    @Select("SELECT * FROM payments WHERE payment_no = #{paymentNo} AND deleted = 0 LIMIT 1")
    Payment selectByPaymentNo(String paymentNo);
}
