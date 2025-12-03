package com.tue.service;

import com.tue.entity.VideoEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface VideoService {
    Page<VideoEntity> searchVideos(String keyword, Pageable pageable);
    List<VideoEntity> getAll();
    VideoEntity getById(Long id);
    VideoEntity save(VideoEntity v);
    void delete(Long id);
}

