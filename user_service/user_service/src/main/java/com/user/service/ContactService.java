package com.user.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "contact-service")
public interface ContactService {
    @GetMapping("/contact/user/{userId}")
    List getContactsOfUser(@PathVariable("userId") Long userId);
}
