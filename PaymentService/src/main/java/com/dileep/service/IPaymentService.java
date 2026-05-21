package com.dileep.service;

import com.dileep.dto.OrderRequest;
import com.dileep.dto.OrderResponse;

public interface IPaymentService {

	OrderResponse createOrder(OrderRequest request) throws Exception;

}
