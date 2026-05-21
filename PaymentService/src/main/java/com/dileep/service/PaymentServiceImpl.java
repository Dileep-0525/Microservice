package com.dileep.service;

import java.time.LocalDateTime;
import java.util.UUID;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.dileep.config.RazorpayConfig;
import com.dileep.dto.OrderRequest;
import com.dileep.dto.OrderResponse;
import com.dileep.entity.PaymentTransactionEntity;
import com.dileep.repository.IPaymentRepository;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentServiceImpl implements IPaymentService {
	private final RazorpayConfig razorpayConfig;
	private final RazorpayClient razorpayClient;
	private final IPaymentRepository paymentRepository;

	@Override
	public OrderResponse createOrder(OrderRequest request) throws Exception {

		log.info("Creating order for subscriber: {}", request.getSubscriberId());

		JSONObject options = new JSONObject();

		// Razorpay accepts amount in paise
		options.put("amount", request.getAmount() * 100);

		options.put("currency", "INR");

		options.put("receipt", "SUB_" + UUID.randomUUID());

		options.put("payment_capture", 1);

		Order order = razorpayClient.orders.create(options);

		PaymentTransactionEntity payment = new PaymentTransactionEntity();

		payment.setSubscriberId(request.getSubscriberId());

		payment.setOrderId(order.get("id"));

		payment.setAmount(request.getAmount());

		payment.setCurrency(order.get("currency"));

		payment.setStatus("CREATED");

		payment.setCreatedDate(LocalDateTime.now());

		paymentRepository.save(payment);

		return OrderResponse.builder().orderId(order.get("id")).amount(request.getAmount())
				.currency(order.get("currency"))
				.keyId(
			            razorpayConfig.getKeyId()
			        )

				.build();
	}
}