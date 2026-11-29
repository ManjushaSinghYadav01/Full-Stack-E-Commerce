package com.e_commerce.auth.client;

import java.util.Map;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name="user-service", url="${services.user.url:http://localhost:8081}")
public interface UserClient {
    @PostMapping("/api/users")
    Map<String,Object> createUser(@RequestBody Map<String,Object> user);
}
