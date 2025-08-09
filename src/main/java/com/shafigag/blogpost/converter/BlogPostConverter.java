package com.shafigag.blogpost.converter;

import com.shafigag.blogpost.dto.BlogPostRequestDTO;
import com.shafigag.blogpost.dto.BlogPostResponseDTO;
import com.shafigag.blogpost.dto.CommentRequestDTO;
import com.shafigag.blogpost.dto.CommentResponseDTO;
import com.shafigag.blogpost.entity.BlogPost;
import com.shafigag.blogpost.entity.Comment;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BlogPostConverter {
    public static BlogPost dtoToEntity(BlogPostRequestDTO dto) {
        BlogPost post = new BlogPost();
        post.setTitle(dto.getTitle());
        post.setContent(dto.getContent());
        post.setCreatedAt(LocalDateTime.now());

        List<Comment> mappedComments = new ArrayList<>();

        if (dto.getComments() != null) {
            for (CommentRequestDTO commentRequestDTO : dto.getComments()){
                Comment c = dtoToEntity(commentRequestDTO);
                c.setPost(post);
                mappedComments.add(c);
            }
        }
        post.setComments(mappedComments);

        return post;
    }

    public static Comment dtoToEntity(CommentRequestDTO dto){
        Comment c = new Comment();

        c.setAuthor(dto.getAuthor());
        c.setText(dto.getText());
        c.setCreatedAt(LocalDateTime.now());

        return c;
    }

    public static BlogPostResponseDTO entityToDto(BlogPost post){
        List<CommentResponseDTO> commentResponseDTOS = new ArrayList<>();
        if (post.getComments() != null) {
            for (Comment c : post.getComments()) {
                commentResponseDTOS.add(entityToDto(c));
            }
        }

        return new BlogPostResponseDTO(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getCreatedAt(),
                commentResponseDTOS
        );
    }

    public static CommentResponseDTO entityToDto(Comment c) {
        return new CommentResponseDTO(
                c.getId(),
                c.getAuthor(),
                c.getText(),
                c.getCreatedAt()
        );
    }
}
