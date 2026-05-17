package com.wuxia.backend.service;

import com.wuxia.backend.model.Novel;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private final Map<String, List<Novel>> favorites = new HashMap<>();

    public void addFavorite(String email, Novel novel) {
        List<Novel> list = favorites.computeIfAbsent(email, k -> new ArrayList<>());
        boolean alreadyAdded = list.stream().anyMatch(n -> novel.getTitle().equals(n.getTitle()));
        if (!alreadyAdded) list.add(novel);
    }

    public List<Novel> getFavorites(String email) {
        return favorites.getOrDefault(email, new ArrayList<>());
    }

    public void removeFavorite(String email, String title) {
        List<Novel> list = favorites.get(email);
        if (list != null) list.removeIf(n -> title.equals(n.getTitle()));
    }

}
