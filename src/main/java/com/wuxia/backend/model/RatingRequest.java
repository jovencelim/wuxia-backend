package com.wuxia.backend.model;

public class RatingRequest {
    private int score;
    private String email;

    public int getScore() { return score; }
    public void setScore(int score) { this.score = score; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
