package com.example.springminiproject.controller;


import com.example.springminiproject.model.PostRequest;
import com.example.springminiproject.model.PostResponse;
import com.example.springminiproject.service.PostService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    private final PostService postService;

    public PostController(PostService postService){
        this.postService = postService;
    }

    @GetMapping("/{id}")
    public PostResponse getPost(@PathVariable Long id){
        return postService.getPost(id);
    }
    
    @PostMapping
    public PostResponse createPost(@RequestBody PostRequest postRequest, @RequestHeader(value = "X-Request-Source", required = false) String source){
        if(source != null){
            System.out.println("Request source: " + source);
        }
        
        return postService.createPost(postRequest);
    }
}
