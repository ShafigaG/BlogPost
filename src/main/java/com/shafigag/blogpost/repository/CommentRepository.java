package com.shafigag.blogpost.repository;

import com.shafigag.blogpost.entity.Comment;
import org.springframework.data.repository.CrudRepository;

public interface CommentRepository extends CrudRepository<Comment, Long> {
}
