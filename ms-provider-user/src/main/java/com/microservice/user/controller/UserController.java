package com.microservice.user.controller;

import com.microservice.user.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class UserController {
    
    @Value("${server.port}")
    private String port;
    
    private static Map<Long, User> userMap = new HashMap<>();
    
    static {
        userMap.put(1L, new User(1L, "account1", "张三", 20, 100.0));
        userMap.put(2L, new User(2L, "account2", "李四", 21, 200.0));
        userMap.put(3L, new User(3L, "account3", "王五", 22, 300.0));
    }
    
    @GetMapping("/user/{id}")
    public User findById(@PathVariable Long id) {
        System.out.println("调用user服务，端口：" + port);
        return userMap.get(id);
    }
}