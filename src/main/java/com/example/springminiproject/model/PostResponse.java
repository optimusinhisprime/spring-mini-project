package com.example.springminiproject.model;

public record PostResponse (
    Long id,
    Long userId,
    String title,
    String body
){}



