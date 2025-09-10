package ru.nexo.animalgram.controller;


import org.springframework.web.bind.annotation.*;
import ru.nexo.animalgram.exteption.UserAlreadyExistException;
import ru.nexo.animalgram.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {
    private final Map<String, User> users = new HashMap<>();

    @PostMapping("/users")
    public User createUser(@RequestBody User user) {
        if (checkEmail(user)) {
            users.put(user.getEmail(), user);

        }
        return user;
    }
    @PutMapping("/users")
    public User updateUser(@RequestBody User user){
        if (checkEmail(user)) {
            users.put(user.getEmail(), user);
            return user;
        }
        return user;
    }

    @GetMapping("/users")
    public List<User> getUser() {
        return new ArrayList<>(users.values());
    }

    private Boolean checkEmail (User user){
        try {
            if (users.containsKey(user.getEmail()) || user.getEmail() == null || user.getEmail().isBlank()) {
                throw new UserAlreadyExistException("Пользователь с указанным email уже существует или email указан неверно", user.getEmail());
            }
            return true;
        } catch (UserAlreadyExistException e) {
            System.out.println(e.getMessage());
            return false;
        }

    }
}
