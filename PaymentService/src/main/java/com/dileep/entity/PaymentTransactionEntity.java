package com.dileep.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name="paymentTransactions")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentTransactionEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private Long subscriberId;

    private String orderId;

    private String paymentId;

    private Double amount;

    private String currency;

    private String status;

    private LocalDateTime createdDate;

	
}
