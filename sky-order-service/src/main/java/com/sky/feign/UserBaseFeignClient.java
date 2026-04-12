package com.sky.feign;

import com.sky.entity.AddressBook;
import com.sky.entity.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "sky-user-base-service")
public interface UserBaseFeignClient {

    @GetMapping("/internal/user-base/users/{id}")
    User getUserById(@PathVariable("id") Long id);

    @GetMapping("/internal/user-base/address-books/{id}")
    AddressBook getAddressBookById(@PathVariable("id") Long id);
}
