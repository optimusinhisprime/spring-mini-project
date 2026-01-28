package com.example.springminiproject.client;

import com.example.springminiproject.model.PostRequest;
import com.example.springminiproject.model.PostResponse;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("https://jsonplaceholder.typicode.com")
public interface JsonPlaceholderClient {

    @GetExchange("/posts/{id}")
    PostResponse getPost(@PathVariable Long id);

    @PostExchange(value = "/posts", contentType = "application/json")
    PostResponse createPost(@RequestBody PostRequest request);
}
