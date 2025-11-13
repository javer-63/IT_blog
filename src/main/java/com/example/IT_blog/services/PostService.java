package com.example.IT_blog.services;

import com.example.IT_blog.dto.PostDto;
import com.example.IT_blog.exceptions.PostNotFoundException;
import com.example.IT_blog.exceptions.PostValidationException;
import com.example.IT_blog.mappers.PostMapper;
import com.example.IT_blog.models.Post;
import com.example.IT_blog.repos.PostRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.transaction.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepo postRepo;
    private final PostMapper postMapper;

    private Post findPostOrThrow(Long id) {
        return postRepo.findById(id)
                .orElseThrow(() -> new PostNotFoundException(id));
    }

    private void validateField(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new PostValidationException(fieldName + " не может быть пустым");
        }
    }

    private void validatePostDto(PostDto postDto) {
        if (postDto == null) {
            throw new PostValidationException("Данные для создания или обновления поста не предоставлены");
        }
        validateField(postDto.getTitle(), "Заголовок");
        validateField(postDto.getDescription(), "Описание");
        validateField(postDto.getContent(), "Содержание");
    }

    private void validatePartialPostDto(PostDto postDto) {
        if (postDto == null) {
            throw new PostValidationException("Данные для частичного обновления поста не предоставлены");
        }
        if (postDto.getTitle() != null) validateField(postDto.getTitle(), "Заголовок");
        if (postDto.getDescription() != null) validateField(postDto.getDescription(), "Описание");
        if (postDto.getContent() != null) validateField(postDto.getContent(), "Содержание");
    }

    public List<PostDto> getAllPosts() {
        return postRepo.findAll().stream()
                .map(postMapper::postToDto)
                .toList();
    }

    public PostDto getPostById(Long id) {
        Post post = findPostOrThrow(id);
        return postMapper.postToDto(post);
    }

    @Transactional
    public PostDto createPost(PostDto postDto) {
        validatePostDto(postDto);
        Post post = postRepo.save(postMapper.dtoToPost(postDto));
        return postMapper.postToDto(post);
    }

    @Transactional
    public PostDto updatePost(Long id, PostDto postDto) {
        validatePostDto(postDto);
        Post post = findPostOrThrow(id);
        postMapper.updatePostFromDto(postDto, post);
        return postMapper.postToDto(postRepo.save(post));
    }

    @Transactional
    public PostDto partUpdatePost(Long id, PostDto postUpdates) {
        validatePartialPostDto(postUpdates);
        Post post = findPostOrThrow(id);
        postMapper.updatePostFromDto(postUpdates, post);
        return postMapper.postToDto(postRepo.save(post));
    }

    @Transactional
    public void deletePostById(Long id) {
        Post post = findPostOrThrow(id);
        postRepo.delete(post);
    }
}