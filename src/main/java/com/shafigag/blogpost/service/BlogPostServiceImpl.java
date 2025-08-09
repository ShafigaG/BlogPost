package com.shafigag.blogpost.service;

import com.shafigag.blogpost.converter.BlogPostConverter;
import com.shafigag.blogpost.dto.BlogPostRequestDTO;
import com.shafigag.blogpost.dto.BlogPostResponseDTO;
import com.shafigag.blogpost.entity.BlogPost;
import com.shafigag.blogpost.repository.BlogPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BlogPostServiceImpl implements BlogPostService{
    @Autowired
    private BlogPostRepository blogPostRepository;

    @Override
    public BlogPostResponseDTO createPost(BlogPostRequestDTO request) {
        BlogPost post = BlogPostConverter.dtoToEntity(request);
        BlogPost saved = blogPostRepository.save(post);
        return BlogPostConverter.entityToDto(saved);
    }

    @Override
    public BlogPostResponseDTO getPostById(Long id) {
        BlogPost post = blogPostRepository.findById(id).orElseThrow(() -> new RuntimeException("Post not found"));
        return BlogPostConverter.entityToDto(post);
    }

}
