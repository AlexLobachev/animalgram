package ru.nexo.animalgram.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import ru.nexo.animalgram.model.Post;
import ru.nexo.animalgram.service.PostService;
import ru.nexo.animalgram.service.UserService;

import java.util.List;


@RestController
public class PostController {
    private final PostService postService;
    private final UserService userService;

    @Autowired
    PostController(PostService postService, UserService userService) {
        this.postService = postService;
        this.userService = userService;
    }

    @PostMapping(value = "/post")
    public Post createPost(@RequestBody Post post) {
        userService.findUserByEmail(post);
        return postService.createPost(post);
    }

    @GetMapping("/posts")
    public List<Post> findAllPosts() {
        return postService.findAllPosts();
    }


}
