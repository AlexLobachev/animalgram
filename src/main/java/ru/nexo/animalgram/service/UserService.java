package ru.nexo.animalgram.service;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.nexo.animalgram.exteption.UserAlreadyExistException;
import ru.nexo.animalgram.exteption.UserNotFoundException;
import ru.nexo.animalgram.model.Post;
import ru.nexo.animalgram.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Service
public class UserService {
    private final Map<String, User> users = new HashMap<>();
    private static final Logger log = LoggerFactory.getLogger(UserService.class);

    public User createUser(User user) {
        if (checkEmail(user)) {
            users.put(user.getEmail(), user);

        }
        return user;
    }

    public User updateUser(User user) {
        if (checkEmail(user)) {
            users.put(user.getEmail(), user);
            return user;
        }
        return user;
    }

    public List<User> getAllUser() {
        return new ArrayList<>(users.values());
    }

    public User findUserByEmail(Post post) {
        try {
            if (users.containsKey(post.getAuthor())) {
                throw new UserNotFoundException("Пользователь " + post.getAuthor() + " не найден");
            }
            return users.get(post.getAuthor());
        } catch (UserNotFoundException e) {
            log.debug(e.getMessage());
            return null;
        }
    }

    private Boolean checkEmail(User user) {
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
