package com.ecommerce.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ecommerce.model.vo.OrderDetailVO;
import com.ecommerce.model.vo.OrderVO;

public interface OrderQueryService {

    Page<OrderVO> getOrderList(Long userId, Integer status, int page, int size);

    OrderDetailVO getOrderDetail(Long userId, Long orderId);
}
