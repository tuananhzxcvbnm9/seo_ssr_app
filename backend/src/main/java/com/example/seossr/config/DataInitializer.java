package com.example.seossr.config;

import com.example.seossr.entity.*;
import com.example.seossr.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final PostRepository postRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        Role userRole = roleRepository.findByName(RoleName.ROLE_USER)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_USER).build()));
        Role adminRole = roleRepository.findByName(RoleName.ROLE_ADMIN)
                .orElseGet(() -> roleRepository.save(Role.builder().name(RoleName.ROLE_ADMIN).build()));

        User admin = userRepository.findByEmail("admin@example.com").orElseGet(() ->
                userRepository.save(User.builder()
                        .email("admin@example.com")
                        .username("admin")
                        .password(passwordEncoder.encode("Admin@123"))
                        .enabled(true)
                        .roles(Set.of(userRole, adminRole))
                        .build())
        );

        Category tech = categoryRepository.findBySlug("tech").orElseGet(() ->
                categoryRepository.save(Category.builder().name("Technology").slug("tech").description("Tech news").build()));

        Tag spring = tagRepository.findBySlug("spring-boot").orElseGet(() ->
                tagRepository.save(Tag.builder().name("Spring Boot").slug("spring-boot").build()));
        Tag nextjs = tagRepository.findBySlug("nextjs").orElseGet(() ->
                tagRepository.save(Tag.builder().name("Next.js").slug("nextjs").build()));

        postRepository.findBySlug("seo-ssr-with-nextjs-and-spring").orElseGet(() -> postRepository.save(Post.builder()
                .title("SEO SSR with Next.js and Spring Boot")
                .slug("seo-ssr-with-nextjs-and-spring")
                .excerpt("Production-ready architecture for SEO friendly fullstack app")
                .content("<h2>Intro</h2><p>This article explains SSR + API architecture.</p>")
                .thumbnail("https://images.unsplash.com/photo-1461749280684-dccba630e2f6")
                .thumbnailAlt("Code editor")
                .status(PostStatus.PUBLISHED)
                .author(admin)
                .category(tech)
                .tags(Set.of(spring, nextjs))
                .seoTitle("SEO SSR with Next.js 14 and Spring Boot 3")
                .seoDescription("Learn how to build indexable SSR pages with scalable Java backend.")
                .seoKeywords("nextjs,spring boot,seo,ssr")
                .canonicalUrl("http://localhost:3000/posts/seo-ssr-with-nextjs-and-spring")
                .ogImage("https://images.unsplash.com/photo-1461749280684-dccba630e2f6")
                .robotsDirective("index,follow")
                .build()));
    }
}
