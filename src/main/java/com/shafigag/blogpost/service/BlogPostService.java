package com.shafigag.blogpost.service;

import com.shafigag.blogpost.dto.BlogPostRequestDTO;
import com.shafigag.blogpost.dto.BlogPostResponseDTO;

public interface BlogPostService {
    BlogPostResponseDTO createPost(BlogPostRequestDTO request);
    BlogPostResponseDTO getPostById(Long id);
}
