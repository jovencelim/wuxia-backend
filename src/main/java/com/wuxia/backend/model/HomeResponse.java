package com.wuxia.backend.model;

import java.util.List;

public class HomeResponse {

    private Novel featured;
    private List<Novel> popular;
    private List<Novel> newReleases;

    public Novel getFeatured() {
        return featured;
    }

    public List<Novel> getPopular() {
        return popular;
    }

    public List<Novel> getNewReleases() {
        return newReleases;
    }

    public void setFeatured(Novel featured) {
        this.featured = featured;
    }

    public void setPopular(List<Novel> popular) {
        this.popular = popular;
    }

    public void setNewReleases(List<Novel> newReleases) {
        this.newReleases = newReleases;
    }
}