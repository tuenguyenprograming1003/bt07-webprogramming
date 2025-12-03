package com.tue.controller;

// This controller was moved to com.tue.videocrud.controller.VideoController.
// Keep this file as a backup but disable Spring component scanning for it by
// removing the @Controller annotation so it won't register duplicate mappings.

import com.tue.entity.VideoEntity;
import com.tue.service.VideoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

// @Controller // intentionally disabled to avoid duplicate mapping with com.tue.videocrud.controller
// @RequestMapping("/videos")
public class VideoController {

    // ...existing code kept for reference but not active as a Spring bean...

    // @Autowired
    // VideoService service;

    // @GetMapping("")
    public String list(@RequestParam(defaultValue = "") String keyword,
                       @PageableDefault(size = 5) Pageable pageable,
                       Model model) {
        Page<VideoEntity> page = null; // placeholder
        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        return "video_list";
    }

    // other methods omitted
}
