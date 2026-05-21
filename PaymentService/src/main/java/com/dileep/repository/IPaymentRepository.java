package com.dileep.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dileep.entity.PaymentTransactionEntity;

public interface IPaymentRepository extends JpaRepository<PaymentTransactionEntity, Long>{

    Optional<PaymentTransactionEntity> findByOrderId(String orderId);

}
