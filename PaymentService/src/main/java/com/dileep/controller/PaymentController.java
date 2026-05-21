package com.dileep.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dileep.dto.OrderRequest;
import com.dileep.dto.OrderResponse;
import com.dileep.service.IPaymentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

	
	private final IPaymentService paymentService;

	@PostMapping("/create-order")
	public ResponseEntity<OrderResponse> createOrder(@RequestBody OrderRequest request) throws Exception {

		return ResponseEntity.ok(paymentService.createOrder(request));
	}
}