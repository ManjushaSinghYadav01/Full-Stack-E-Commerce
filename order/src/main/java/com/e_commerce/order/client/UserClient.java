package com.e_commerce.order.client;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="user-service", url="${services.user.url:http://localhost:8081}")
public interface UserClient {
    @GetMapping("/api/users/{id}")
    Map<String,Object> getUser(@PathVariable("id") Long id);
}
