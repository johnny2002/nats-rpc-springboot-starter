package com.github.rongfengliang;


import org.mvnsearch.spring.boot.nats.annotation.NatsExchange;
import org.mvnsearch.spring.boot.nats.annotation.ServiceExchange;
import reactor.core.publisher.Mono;

@NatsExchange(path = "UserService", contentType = "application/json")
public interface UserService {

    @ServiceExchange("hello")
    Mono<String> hello(User user);
}