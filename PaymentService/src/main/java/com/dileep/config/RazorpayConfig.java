package com.dileep.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.razorpay.RazorpayClient;

import lombok.Getter;
import lombok.Setter;

@Configuration
//@ConfigurationProperties(prefix="razorpay")
@Getter
@Setter
public class RazorpayConfig {

    private String keyId = "rzp_test_SrxYqVP1mZSqqu";

    private String keySecret = "gJTFatVFdtZZBiVnms3M89Fg";

    @Bean
    public RazorpayClient razorpayClient()
            throws Exception {

        return new RazorpayClient(
                keyId,
                keySecret
        );
    }
}