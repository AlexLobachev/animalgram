package ru.nexo.animalgram.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.nexo.animalgram.model.Post;

import java.util.ArrayList;
import java.util.List;

@RestController
public class PostController {
    private final List<Post> posts = new ArrayList<>();

    @PostMapping(value = "/post")
    public Post createPost(@RequestBody Post post) {
        posts.add(post);
        return post;
    }

    @GetMapping("/posts")
    public List<Post> findAllPosts() {
        return posts;
    }


}
