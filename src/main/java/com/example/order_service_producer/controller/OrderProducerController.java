package com.example.order_service_producer.controller;

import com.example.order_service_producer.model.OrderEvent;
import com.example.order_service_producer.service.OrderProducer;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class OrderProducerController {

    private final OrderProducer producer;

    public OrderProducerController(OrderProducer producer) {
        this.producer = producer;
    }

    @PostMapping("/create")
    public String createOrder(@RequestBody OrderEvent event){
        producer.sendOrder(event);
        return "Order sent to Kafka";
    }
}
