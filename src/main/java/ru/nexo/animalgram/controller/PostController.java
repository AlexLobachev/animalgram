package ru.nexo.animalgram.controller;

import org.springframework.web.bind.annotation.*;
import ru.nexo.animalgram.model.Post;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PostController {
    private final List<Post> posts = new ArrayList<>();

    @GetMapping("/posts")
    public List<Post> findAll() {
        return posts;
    }

    @PostMapping(value = "/post")
    public Post create(@RequestBody Post post) {
        posts.add(post);
        return post;
    }
}
