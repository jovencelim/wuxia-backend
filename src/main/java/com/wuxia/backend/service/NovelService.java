package com.wuxia.backend.service;

import com.wuxia.backend.model.HomeResponse;
import com.wuxia.backend.model.Novel;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NovelService {

    public HomeResponse getHomeData() {
        HomeResponse res = new HomeResponse();

        // Featured novel
        res.setFeatured(new Novel(
                "Beyond The Timescape",
                "ErGen",
                "http://10.0.2.2:8080/images/btt_cover.png"
        ));

        // Popular novels
        res.setPopular(List.of(
                new Novel("Tribulation of Myriad Races", "I Eat Tomatoes", "http://10.0.2.2:8080/images/tmr_cover.png"),
                new Novel("Martial God Asura", "Kindhearted Bee", "http://10.0.2.2:8080/images/mga_cover.png"),
                new Novel("An Alchemist's Path to Eternity", "Unknown", "http://10.0.2.2:8080/images/ape_cover.png"),
                new Novel("Against Gods", "Mars Gravity", "http://10.0.2.2:8080/images/atg_cover.png")
        ));

        // Newly released novels
        res.setNewReleases(List.of(
                new Novel("The Overlord", "Kugane Maruyama", "http://10.0.2.2:8080/images/tofp_cover.png"),
                new Novel("Immortality Simulator", "Unknown", "http://10.0.2.2:8080/images/is_cover.png"),
                new Novel("Roadmap to the Boundless Sky", "Unknown", "http://10.0.2.2:8080/images/rbs_cover.png"),
                new Novel("The Last Place Hero's Return", "Unknown", "http://10.0.2.2:8080/images/tlphr_cover.png")
        ));

        return res;
    }
}