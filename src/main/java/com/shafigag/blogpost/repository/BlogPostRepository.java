package com.shafigag.blogpost.repository;

import com.shafigag.blogpost.entity.BlogPost;
import org.springframework.data.repository.CrudRepository;

public interface BlogPostRepository extends CrudRepository<BlogPost, Long> {
}
