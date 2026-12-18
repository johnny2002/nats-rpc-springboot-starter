package com.github.rongfengliang;


import org.mvnsearch.spring.boot.nats.annotation.NatsService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;
import reactor.core.publisher.Mono;

@Controller
@MessageMapping("UserService")
@NatsService(name = "UserService", version = "0.0.1", description = "user service")
public class UserNatsService {
    @MessageMapping("hello")
    public String hello(@Payload User user) {
        return "Hello " + user.getNick();
    }
}
