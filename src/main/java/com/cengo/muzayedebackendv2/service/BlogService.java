package com.cengo.muzayedebackendv2.service;

import com.cengo.muzayedebackendv2.domain.entity.Blog;
import com.cengo.muzayedebackendv2.domain.request.BlogSaveRequest;
import com.cengo.muzayedebackendv2.domain.request.BlogUpdateRequest;
import com.cengo.muzayedebackendv2.domain.response.admin.BlogAdminListResponse;
import com.cengo.muzayedebackendv2.domain.response.admin.BlogAdminResponse;
import com.cengo.muzayedebackendv2.domain.response.blog.BlogResponse;
import com.cengo.muzayedebackendv2.mapper.BlogMapper;
import com.cengo.muzayedebackendv2.repository.BlogRepository;
import com.cengo.muzayedebackendv2.service.base.BaseEntityService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class BlogService extends BaseEntityService<Blog, BlogRepository> {

    private final BlogMapper blogMapper;

    protected BlogService(BlogRepository repository, BlogMapper blogMapper) {
        super(repository);
        this.blogMapper = blogMapper;
    }

    @Transactional
    public BlogAdminResponse saveBlog(BlogSaveRequest request) {
        Blog blog = save(blogMapper.convertToBlog(request));
        return blogMapper.convertToBlogAdminResponse(blog);
    }

    @Transactional
    public BlogAdminResponse updateBlog(UUID blogId, BlogUpdateRequest request) {
        Blog blog = getById(blogId);
        blogMapper.updateBlog(blog, request);

        return blogMapper.convertToBlogAdminResponse(save(blog));
    }

    @Transactional
    public void deleteBlog(UUID blogId) {
        Blog blog = getById(blogId);
        delete(blog);
    }

    public BlogAdminResponse adminGetBlogById(UUID blogId) {
        Blog blog = getById(blogId);
        return blogMapper.convertToBlogAdminResponse(blog);
    }

    public Page<BlogAdminListResponse> adminGetAllBlogs(Pageable pageable) {
        Page<Blog> blogs = findAll(pageable);
        return blogs.map(blogMapper::convertToBlogAdminListResponse);
    }

    public Page<BlogResponse> getAllBlogs(Pageable pageable) {
        Page<Blog> blogs = findAll(pageable);
        return blogs.map(blogMapper::convertToBlogResponse);
    }

    public BlogResponse getBlogById(UUID blogId) {
        Blog blog = getById(blogId);
        return blogMapper.convertToBlogResponse(blog);
    }
}
