package com.example.demo.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.Dto.PostFeedDto;
import com.example.demo.Entity.Posts;
import com.example.demo.Repository.postsRepository;

@Service
public class PostService {

    @Autowired
    private postsRepository postrec;

    public Posts createPost(Posts post) {
        post.setCreatedDate(LocalDate.now());
        return postrec.save(post);
    }

    public List<PostFeedDto> getHomeFeed() {

        List<Posts> posts = postrec.findAll(
                Sort.by(Sort.Direction.DESC, "createdDate")
        );

        return posts.stream()
                .map(post -> new PostFeedDto(
                        post.getPostId(),
                        post.getTitle(),
                        post.getContent(),
                        post.getUser() != null ? post.getUser().getUsername() : "unknown",
                        post.getCreatedDate()
                ))
                .toList();
    }
    public Posts getPostById(Long id) {
        return postrec.findById(id)
                .orElseThrow(() -> new RuntimeException("Post not found"));
    }
}