package com.wuxia.backend.model;

public class Chapter {
    private int number;
    private String title;
    private String body;

    public Chapter() {}

    public Chapter(int number, String title, String body) {
        this.number = number;
        this.title = title;
        this.body = body;
    }

    public int getNumber() { return number; }
    public String getTitle() { return title; }
    public String getBody() { return body; }
    public void setNumber(int number) { this.number = number; }
    public void setTitle(String title) { this.title = title; }
    public void setBody(String body) { this.body = body; }
}
