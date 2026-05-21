package com.vd.client;

import java.util.concurrent.CompletableFuture;

import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.vd.dto.UserProfileResponse;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceClient {

    private final WebClient webClient;

    
    /*In This Method we are calling user service without passing the JWT*/
//    @CircuitBreaker(name = "userService",fallbackMethod = "fallbackUser")
//    @Retry(name = "userService")
//    @TimeLimiter(name = "userService")
//    public CompletableFuture<UserProfileResponse> getUser(Long userId) {
//
//        return webClient.get().uri("http://localhost:8097/users/" + userId)
//                .header(HttpHeaders.AUTHORIZATION,"Bearer YOUR_TOKEN")
//                .retrieve()
//                .bodyToMono(UserProfileResponse.class)
//                .toFuture();
//    }

    
    
	@CircuitBreaker(name = "userService", fallbackMethod = "fallbackUser")
    @Retry(name = "userService")
    @TimeLimiter(name = "userService")
	public CompletableFuture<UserProfileResponse> getUser(Long userId, String authorizationHeader) {

        return webClient.get()
                .uri("http://localhost:8097/users/" + userId)
				.header(HttpHeaders.AUTHORIZATION, authorizationHeader)
                .retrieve()
                .bodyToMono(UserProfileResponse.class)
                .toFuture();
    }
    
    
    
	/*In This Method we are setting the userId and name as response    */
//    public CompletableFuture<UserProfileResponse>
//    fallbackUser(Long userId, Exception ex) {
//        UserProfileResponse response = new UserProfileResponse();
//        response.setId(userId);
//        response.setName("Fallback User");
//        return CompletableFuture.completedFuture(response);
//    }
    
    
    /*Here we are returning some default/fake user data for the user when userservice is down */
//    public CompletableFuture<UserProfileResponse>
//    fallbackUser(Long userId, Exception ex) {
//        System.out.println("Fallback triggered because User Service is DOWN");
//        UserProfileResponse response = new UserProfileResponse();
//        response.setId(-1L);
//        response.setName("FALLBACK_USER");
//        response.setEmail("service-down@gmail.com");
//        response.setDepartment("N/A");
//        response.setRole("FALLBACK");
//        return CompletableFuture.completedFuture( response);
//    }
    
    
    /* This is example production level fallback method 
    	We are maintaining the status as pending and also implemented kafka for retries
    */
//	public CompletableFuture<PaymentResponse> paymentFallback(OrderRequest request, Exception ex) {
//		Order order = new Order();
//		order.setStatus("PAYMENT_PENDING");
//		orderRepository.save(order);
//		kafkaTemplate.send("payment-retry-topic", request);
//		return CompletableFuture.completedFuture(new PaymentResponse("Payment queued for retry"));
//	}
    
    
	/*
	 * If we remove authorizationHeader then
	 *  Resilience4j tries to find matching fallback signature and fails.
	*/	
    public CompletableFuture<UserProfileResponse>
			fallbackUser(Long userId, String authorizationHeader, Exception ex) {

		System.out.println("Fallback triggered because User Service is DOWN");

		UserProfileResponse response = new UserProfileResponse();

        response.setId(-1L);
        response.setName("FALLBACK_USER");
        response.setEmail("fallback@gmail.com");
        response.setDepartment("N/A");
        response.setRole("FALLBACK");

		return CompletableFuture.completedFuture(response);
    }
    
}