package com.example.springminiproject.service;

import com.example.springminiproject.client.JsonPlaceholderClient;
import com.example.springminiproject.exception.ExternalApiException;
import com.example.springminiproject.model.PostRequest;
import com.example.springminiproject.model.PostResponse;
import org.springframework.stereotype.Service;

@Service
public class PostService {
    private final JsonPlaceholderClient client;

    public PostService(JsonPlaceholderClient client){
        this.client = client;
    }

    public PostResponse getPost(Long id){
        try{
            return client.getPost(id);
        } catch(Exception ex){
            throw new ExternalApiException("Failed to create post " + id, ex);
        }

    }

    public PostResponse createPost(PostRequest request){
        try{
            return client.createPost(request);
        } catch (Exception ex) {
            throw new ExternalApiException("Failed to create post", ex);
        }
    }

}
