package ru.nexo.animalgram.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import ru.nexo.animalgram.controller.PostController;
import ru.nexo.animalgram.model.Post;

import java.util.ArrayList;
import java.util.List;

@Service
public class PostService {
    private final List<Post> posts = new ArrayList<>();

    private static final Logger log = LoggerFactory.getLogger(PostController.class);

    public Post createPost(Post post) {
        log.info("Получен запрос от пользователя: {}", post.getAuthor());
        posts.add(post);
        log.debug("Текущее количество постов: {}", posts.size());
        return post;
    }

    public List<Post> findAllPosts() {
        return posts;
    }
}
