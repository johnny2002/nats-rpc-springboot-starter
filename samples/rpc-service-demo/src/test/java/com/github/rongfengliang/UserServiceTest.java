package com.github.rongfengliang;

import io.nats.client.Connection;
import io.nats.client.Nats;
import org.junit.Test;
import org.mvnsearch.spring.boot.nats.client.NatsExchangeProxyFactory;

import java.io.IOException;

public class UserServiceTest {

    @Test
    public void testServiceCall() throws IOException, InterruptedException {
        Connection nc = Nats.connect("nats://10.16.10.109:24222");
        UserService userService = NatsExchangeProxyFactory.buildStub(nc, UserService.class);
        userService.hello(new User(1, "rongfeng")).subscribe( min -> System.out.println(min));
        System.out.println("done");
        try {
            Thread.sleep(2010);
        } catch (InterruptedException e) {
           System.out.println(e);
        }
        System.out.println("exit");
    }
}