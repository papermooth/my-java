package com.microservice.order.service;

import com.microservice.order.entity.Order;
import com.microservice.order.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class OrderService {
    
    @Autowired
    private RestTemplate restTemplate;
    
    public Order getOrder(Long id) {
        // 模拟订单数据
        Order order = new Order(id, 1L, "P001", 1, 100.0);
        
        // 调用user服务获取用户信息
        User user = restTemplate.getForObject("http://ms-provider-user/user/" + order.getUserId(), User.class);
        order.setUser(user);
        
        return order;
    }
}