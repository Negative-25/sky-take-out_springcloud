package com.sky.controller.internal;

import com.sky.entity.AddressBook;
import com.sky.entity.User;
import com.sky.service.AddressBookService;
import com.sky.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/internal/user-base")
public class InternalUserBaseController {

    private final UserService userService;
    private final AddressBookService addressBookService;

    public InternalUserBaseController(UserService userService, AddressBookService addressBookService) {
        this.userService = userService;
        this.addressBookService = addressBookService;
    }

    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getById(id);
    }

    @GetMapping("/address-books/{id}")
    public AddressBook getAddressBookById(@PathVariable Long id) {
        return addressBookService.getById(id);
    }
}
