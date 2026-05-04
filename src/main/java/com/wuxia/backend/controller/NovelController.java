package com.wuxia.backend.controller;

import com.wuxia.backend.model.HomeResponse;
import com.wuxia.backend.service.NovelService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/novels")
public class NovelController {

    private final NovelService novelService;

    public NovelController(NovelService novelService) {
        this.novelService = novelService;
    }

    @GetMapping
    public HomeResponse getHomeData() {
        return novelService.getHomeData();
    }
}