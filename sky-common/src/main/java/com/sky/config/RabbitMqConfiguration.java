package com.sky.config;

import com.sky.constant.MqConstant;
import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.Queue;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfiguration {

    @Bean
    public TopicExchange skyTopicExchange() {
        return new TopicExchange(MqConstant.SKY_TOPIC_EXCHANGE, true, false);
    }

    @Bean
    public Queue cacheEvictQueue() {
        return new Queue(MqConstant.CACHE_EVICT_QUEUE, true);
    }

    @Bean
    public Queue shopStatusQueue() {
        return new Queue(MqConstant.SHOP_STATUS_QUEUE, true);
    }

    @Bean
    public Queue orderNoticeQueue() {
        return new Queue(MqConstant.ORDER_NOTICE_QUEUE, true);
    }

    @Bean
    public Binding cacheEvictBinding(Queue cacheEvictQueue, TopicExchange skyTopicExchange) {
        return BindingBuilder.bind(cacheEvictQueue).to(skyTopicExchange).with(MqConstant.CACHE_EVICT_ROUTING_KEY);
    }

    @Bean
    public Binding shopStatusBinding(Queue shopStatusQueue, TopicExchange skyTopicExchange) {
        return BindingBuilder.bind(shopStatusQueue).to(skyTopicExchange).with(MqConstant.SHOP_STATUS_ROUTING_KEY);
    }

    @Bean
    public Binding orderNoticeBinding(Queue orderNoticeQueue, TopicExchange skyTopicExchange) {
        return BindingBuilder.bind(orderNoticeQueue).to(skyTopicExchange).with(MqConstant.ORDER_NOTICE_ROUTING_KEY);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new Jackson2JsonMessageConverter();
    }
}
