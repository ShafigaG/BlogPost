package com.shafigag.blogpost.controller;

import com.shafigag.blogpost.dto.BlogPostRequestDTO;
import com.shafigag.blogpost.dto.BlogPostResponseDTO;
import com.shafigag.blogpost.service.BlogPostService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/posts")
public class BlogPostController {

    @Autowired
    private BlogPostService blogPostService;

    @PostMapping
    public BlogPostResponseDTO createPost(@Valid @RequestBody BlogPostRequestDTO blogPostRequestDTO){
        return blogPostService.createPost(blogPostRequestDTO);
    }

    @GetMapping("/{id}")
    public BlogPostResponseDTO getPostById(@PathVariable Long id) {
        return blogPostService.getPostById(id);
    }
}
