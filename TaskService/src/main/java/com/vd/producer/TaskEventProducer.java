package com.vd.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.vd.dto.TaskCreatedEvent;

import lombok.RequiredArgsConstructor;


@Service
@RequiredArgsConstructor
public class TaskEventProducer {

    private final KafkaTemplate<String,TaskCreatedEvent> kafkaTemplate;

    private static final String TOPIC =
            "task-created-topic";

	public void publishTaskCreatedEvent(TaskCreatedEvent event) {

		kafkaTemplate.send(TOPIC, event);

		System.out.println("Task Event Published: " + event.getTitle());
	}
}