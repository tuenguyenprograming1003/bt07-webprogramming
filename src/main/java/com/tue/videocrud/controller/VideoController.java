package com.tue.videocrud.controller;

import com.tue.videocrud.entity.Video;
import com.tue.videocrud.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/videos")
public class VideoController {

    @Autowired
    VideoService service;

    @GetMapping("")
    public String list(@RequestParam(defaultValue = "") String keyword,
                       @PageableDefault(size = 5) Pageable pageable,
                       Model model) {
        Page<Video> page = service.searchVideos(keyword, pageable);
        model.addAttribute("page", page);
        model.addAttribute("keyword", keyword);
        return "video_list";
    }

    @GetMapping("/admin")
    public String adminList(Model model) {
        model.addAttribute("videos", service.getAll());
        return "video_list_admin";
    }

    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("video", new Video());
        return "video_form";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("video", service.getById(id));
        return "video_form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Video v) {
        service.save(v);
        return "redirect:/videos";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/videos";
    }
}
