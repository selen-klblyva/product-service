package com.example.productservice.client;

import com.example.productservice.model.dto.UserDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "auth-service", url = "http://localhost:8081/api/auth")
public interface AuthClient {

    @GetMapping("/validate-token")
    boolean validateToken(@RequestHeader("Authorization") String token);

    @GetMapping("/users/{userId}")
    UserDto getUserById(@PathVariable("userId") String userId);
}
