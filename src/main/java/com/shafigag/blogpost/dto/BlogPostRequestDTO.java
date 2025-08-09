package com.shafigag.blogpost.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BlogPostRequestDTO {
    @NotBlank
    private String title;

    @NotBlank
    private String content;

    private List<CommentRequestDTO> comments;
}
