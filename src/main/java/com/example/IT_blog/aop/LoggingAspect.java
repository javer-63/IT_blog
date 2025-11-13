package com.example.IT_blog.aop;

import com.example.IT_blog.dto.PostDto;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class LoggingAspect {
    @Around("execution(* com.example.IT_blog.services.PostService.*(..))")
    public Object logServiceMethods(ProceedingJoinPoint joinPoint) throws Throwable {
        Object[] args = joinPoint.getArgs();
        Object result = joinPoint.proceed();

        switch (joinPoint.getSignature().getName()) {
            case "getAllPosts" -> log.info("Все посты получены");
            case "getPostById" -> {
                if (args.length > 0 && args[0] instanceof Long id) log.info("Пост с ID {} найден", id);
            }
            case "createPost" -> {
                if (args.length > 0 && args[0] instanceof PostDto postDto) log.info("Пост '{}' создан", postDto.getTitle());
            }
            case "updatePost", "partUpdatePost" -> {
                if (args.length > 0 && args[0] instanceof Long id) log.info("Пост с ID {} обновлен", id);
            }
            case "deletePostById" -> {
                if (args.length > 0 && args[0] instanceof Long id) log.info("Пост с ID {} удален", id);
            }
        }
        return result;
    }
}