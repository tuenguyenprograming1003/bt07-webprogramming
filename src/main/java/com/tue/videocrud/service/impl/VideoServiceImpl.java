package com.tue.videocrud.service.impl;

import com.tue.videocrud.entity.Video;
import com.tue.videocrud.repository.VideoRepository;
import com.tue.videocrud.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VideoServiceImpl implements VideoService {

    @Autowired
    VideoRepository repo;

    @Override
    public Page<Video> searchVideos(String kw, Pageable p) {
        return repo.findByTitleContaining(kw, p);
    }

    @Override
    public List<Video> getAll() {
        return repo.findAll();
    }

    @Override
    public Video getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public Video save(Video v) {
        return repo.save(v);
    }

    @Override
    public void delete(Long id) {
        repo.deleteById(id);
    }
}

