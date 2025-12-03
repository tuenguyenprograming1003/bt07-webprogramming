package com.tue.videocrud.service;

import com.tue.videocrud.entity.Video;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface VideoService {
    Page<Video> searchVideos(String keyword, Pageable pageable);
    List<Video> getAll();
    Video getById(Long id);
    Video save(Video v);
    void delete(Long id);
}

