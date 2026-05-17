package com.wuxia.backend.service;

import com.wuxia.backend.model.Chapter;
import com.wuxia.backend.model.HomeResponse;
import com.wuxia.backend.model.Novel;
import com.wuxia.backend.model.RatingResponse;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class NovelService {

    private static final String BODY_1 =
        "Lorem ipsum dolor sit amet, consectetur adipiscing elit. Nam tempor nisl nibh. " +
        "Praesent ut justo purus, vitae condimentum ipsum nibh eu odio. Proin sed ornare ligula. " +
        "Sed volutpat risus viverra pharetra semper. Phasellus eget felis ante.\n\n" +
        "Vestibulum aliquam ipsum felis, quis consequat tortor malesuada sed. Praesent mattis " +
        "imperdiet quam sed pretium. Morbi eros dolor, viverra a urna mattis, laoreet suscipit ligula.\n\n" +
        "Integer vitae pellentesque metus, quis tincidunt diam. Integer sit amet ligula ex. " +
        "Morbi ac quam et diam eleifend lobortis. Sed rutrum rutrum orci, id ultricies erat aliquet et. " +
        "Aenean eget dui non odio blandit aliquam.";

    private static final String BODY_2 =
        "Duis interdum felis at sapien aliquet tempor eget a magna. Curabitur vestibulum semper accumsan. " +
        "Orci varius natoque penatibus et magnis dis parturient montes, nascetur ridiculus mus. " +
        "Ut eu metus ullamcorper, consequat lectus et, tempus metus.\n\n" +
        "Suspendisse quam sem, mattis at eros ac, dictum ullamcorper velit. Nunc laoreet sem sapien, " +
        "at rhoncus lorem ornare eget. Maecenas sed rhoncus sapien, id consequat nisi.\n\n" +
        "Fusce convallis libero leo, id consectetur urna consequat eget. Vivamus nisi risus, " +
        "congue at arcu id, venenatis hendrerit nibh. Suspendisse habitant morbi tristique senectus.";

    private static final String BODY_3 =
        "Pellentesque habitant morbi tristique senectus et netus et malesuada fames ac turpis egestas. " +
        "Aliquam erat volutpat. Nulla facilisi. Sed tempus urna a augue consequat, at faucibus neque lobortis.\n\n" +
        "Mauris at enim libero. Sed mattis augue non nulla blandit, a dapibus urna faucibus. " +
        "Quisque consequat orci sit amet velit interdum malesuada.\n\n" +
        "Nunc at risus et odio finibus ultricies. Morbi porttitor, odio nec eleifend blandit, " +
        "neque metus tincidunt eros, non rhoncus nibh lectus quis leo. Praesent vulputate leo libero.";

    private static final List<Chapter> DEFAULT_CHAPTERS = List.of(
            new Chapter(1, "Chapter 1: The New Beginning", BODY_1),
            new Chapter(2, "Chapter 2: Into the Unknown", BODY_2),
            new Chapter(3, "Chapter 3: The Trial Begins", BODY_3)
    );

    private final List<Novel> newReleases = new ArrayList<>(List.of(
            new Novel("The Overlord of Puluo", "Kugane Maruyama", "http://10.0.2.2:8080/images/tofp_cover.png"),
            new Novel("Immortality Simulator", "Unknown", "http://10.0.2.2:8080/images/is_cover.png"),
            new Novel("Roadmap to the Boundless Sky", "Unknown", "http://10.0.2.2:8080/images/rbs_cover.png"),
            new Novel("The Last Place Hero's Return", "Unknown", "http://10.0.2.2:8080/images/tlphr_cover.png")
    ));

    private final Map<String, List<Chapter>> chapterMap = buildChapterMap();
    private final Map<String, Map<String, Integer>> ratings = new HashMap<>();

    private static Map<String, List<Chapter>> buildChapterMap() {
        Map<String, List<Chapter>> map = new HashMap<>();
        String[] titles = {
            "Beyond The Timescape", "Tribulation of Myriad Races", "Martial God Asura",
            "An Alchemist's Path to Eternity", "Against Gods", "The Overlord",
            "Immortality Simulator", "Roadmap to the Boundless Sky", "The Last Place Hero's Return"
        };
        for (String title : titles) {
            map.put(title, new ArrayList<>(DEFAULT_CHAPTERS));
        }
        return map;
    }

    public HomeResponse getHomeData() {
        HomeResponse res = new HomeResponse();
        res.setFeatured(new Novel("Beyond The Timescape", "ErGen", "http://10.0.2.2:8080/images/btt_cover.png"));
        res.setPopular(List.of(
                new Novel("Tribulation of Myriad Races", "I Eat Tomatoes", "http://10.0.2.2:8080/images/tmr_cover.png"),
                new Novel("Martial God Asura", "Kindhearted Bee", "http://10.0.2.2:8080/images/mga_cover.png"),
                new Novel("An Alchemist's Path to Eternity", "Unknown", "http://10.0.2.2:8080/images/ape_cover.png"),
                new Novel("Against Gods", "Mars Gravity", "http://10.0.2.2:8080/images/atg_cover.png")
        ));
        res.setNewReleases(new ArrayList<>(newReleases));
        return res;
    }

    public Novel addToNewReleases(Novel novel) {
        newReleases.add(0, novel);
        return novel;
    }

    public Novel updateInNewReleases(String oldTitle, Novel updated) {
        for (int i = 0; i < newReleases.size(); i++) {
            if (newReleases.get(i).getTitle().equals(oldTitle)) {
                newReleases.set(i, updated);
                return updated;
            }
        }
        return null;
    }

    public boolean removeFromNewReleases(String title) {
        return newReleases.removeIf(n -> n.getTitle().equals(title));
    }

    public List<Novel> getAllNovels() {
        HomeResponse home = getHomeData();
        List<Novel> all = new ArrayList<>();
        all.add(home.getFeatured());
        all.addAll(home.getPopular());
        all.addAll(home.getNewReleases());
        all.sort(Comparator.comparing(n -> n.getTitle().toLowerCase()));
        return all;
    }

    public List<Novel> getNovelsByAuthor(String author) {
        return getAllNovels().stream()
                .filter(n -> author.equalsIgnoreCase(n.getAuthor()))
                .collect(Collectors.toList());
    }

    public List<Novel> searchNovels(String q) {
        String lower = q.toLowerCase();
        HomeResponse home = getHomeData();
        List<Novel> all = new ArrayList<>();
        all.add(home.getFeatured());
        all.addAll(home.getPopular());
        all.addAll(home.getNewReleases());
        return all.stream()
                .filter(n -> n.getTitle().toLowerCase().contains(lower)
                          || n.getAuthor().toLowerCase().contains(lower))
                .collect(Collectors.toList());
    }

    public Chapter getChapter(String title, int num) {
        List<Chapter> chapters = chapterMap.getOrDefault(title, DEFAULT_CHAPTERS);
        return chapters.stream()
                .filter(c -> c.getNumber() == num)
                .findFirst()
                .orElse(DEFAULT_CHAPTERS.isEmpty() ? null : DEFAULT_CHAPTERS.get(0));
    }

    public RatingResponse addRating(String title, String email, int score) {
        ratings.computeIfAbsent(title, k -> new HashMap<>()).put(email, score);
        return buildRatingResponse(title);
    }

    public RatingResponse getRating(String title) {
        return buildRatingResponse(title);
    }

    private RatingResponse buildRatingResponse(String title) {
        Collection<Integer> scores = ratings.getOrDefault(title, new HashMap<>()).values();
        double avg = scores.stream().mapToInt(i -> i).average().orElse(0.0);
        RatingResponse res = new RatingResponse();
        res.setAverage(Math.round(avg * 10.0) / 10.0);
        res.setCount(scores.size());
        return res;
    }
}
