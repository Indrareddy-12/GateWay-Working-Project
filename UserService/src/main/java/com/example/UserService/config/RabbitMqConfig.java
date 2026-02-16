//package com.example.UserService.config;
//
//import org.springframework.amqp.core.*;
//import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
//import org.springframework.amqp.support.converter.MessageConverter;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//@Configuration
//public class RabbitMqConfig {
//
//    @Bean
//    public Queue paymentQueue() {
//        return QueueBuilder.durable("payment.queue").build();
//    }
//
//    @Bean
//    public TopicExchange exchange() {
//        return new TopicExchange("app.exchange");
//    }
//
//    @Bean
//    public Binding paymentBinding(Queue paymentQueue, TopicExchange exchange) {
//        return BindingBuilder
//                .bind(paymentQueue)
//                .to(exchange)
//                .with("pay.*");
//    }
//    @Bean
//    public MessageConverter messageConverter(){
//        return new Jackson2JsonMessageConverter();
//    }
//
//}
