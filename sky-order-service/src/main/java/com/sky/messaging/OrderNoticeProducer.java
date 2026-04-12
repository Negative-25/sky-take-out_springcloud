package com.sky.messaging;

import com.sky.constant.MqConstant;
import com.sky.event.OrderNoticeEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
public class OrderNoticeProducer {

    private final RabbitTemplate rabbitTemplate;

    public OrderNoticeProducer(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void send(OrderNoticeEvent event) {
        rabbitTemplate.convertAndSend(MqConstant.SKY_TOPIC_EXCHANGE, MqConstant.ORDER_NOTICE_ROUTING_KEY, event);
    }
}
