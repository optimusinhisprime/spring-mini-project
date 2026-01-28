package com.example.springminiproject.model;

public record PostRequest (
        Long userId,
        String title,
        String body
){}