package com.wuxia.backend.controller;

import com.wuxia.backend.model.Chapter;
import com.wuxia.backend.model.HomeResponse;
import com.wuxia.backend.model.Novel;
import com.wuxia.backend.model.RatingRequest;
import com.wuxia.backend.model.RatingResponse;
import com.wuxia.backend.service.NovelService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/novels")
@CrossOrigin(origins = "*")
public class NovelController {

    private final NovelService novelService;

    public NovelController(NovelService novelService) {
        this.novelService = novelService;
    }

    @GetMapping
    public HomeResponse getHomeData() {
        return novelService.getHomeData();
    }

    @GetMapping("/all")
    public List<Novel> getAllNovels() {
        return novelService.getAllNovels();
    }

    @GetMapping("/author/{username}")
    public List<Novel> getNovelsByAuthor(@PathVariable String username) {
        return novelService.getNovelsByAuthor(username);
    }

    @GetMapping("/search")
    public List<Novel> searchNovels(@RequestParam String q) {
        return novelService.searchNovels(q);
    }

    @PostMapping
    public Novel publishNovel(@RequestBody Novel novel) {
        return novelService.addToNewReleases(novel);
    }

    @PutMapping("/{title}")
    public ResponseEntity<Novel> updateNovel(@PathVariable String title, @RequestBody Novel updated) {
        Novel result = novelService.updateInNewReleases(title, updated);
        return result != null ? ResponseEntity.ok(result) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{title}")
    public ResponseEntity<Void> deleteNovel(@PathVariable String title) {
        boolean removed = novelService.removeFromNewReleases(title);
        return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    @GetMapping("/{title}/chapters/{num}")
    public ResponseEntity<Chapter> getChapter(@PathVariable String title, @PathVariable int num) {
        Chapter chapter = novelService.getChapter(title, num);
        return chapter != null ? ResponseEntity.ok(chapter) : ResponseEntity.notFound().build();
    }

    @PostMapping("/{title}/rate")
    public RatingResponse rateNovel(@PathVariable String title, @RequestBody RatingRequest request) {
        return novelService.addRating(title, request.getEmail(), request.getScore());
    }

    @GetMapping("/{title}/rating")
    public RatingResponse getRating(@PathVariable String title) {
        return novelService.getRating(title);
    }
}
