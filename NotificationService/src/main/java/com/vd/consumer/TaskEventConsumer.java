package com.vd.consumer;

import org.springframework.kafka.annotation.DltHandler;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

import com.vd.dto.TaskCreatedEvent;

@Service
public class TaskEventConsumer {

	@RetryableTopic(attempts = "3", backoff = @Backoff(delay = 2000), dltTopicSuffix = "-dlt")
	@KafkaListener(topics = "task-created-topic", groupId = "notification-group")
	public void consume(TaskCreatedEvent event) {

		System.out.println("Received Event: " + event.getTitle());
		// Simulate failure
		if (event.getTitle().contains("FAIL")) {
			throw new RuntimeException("Notification sending failed");
		}
		System.out.println("Notification sent successfully");
	}

	@DltHandler
	public void dlt(TaskCreatedEvent event) {

		System.out.println("Message moved to DLT: " + event.getTitle());
	}
}