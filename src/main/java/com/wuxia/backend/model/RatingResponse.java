package com.wuxia.backend.model;

public class RatingResponse {
    private double average;
    private int count;

    public double getAverage() { return average; }
    public int getCount() { return count; }
    public void setAverage(double average) { this.average = average; }
    public void setCount(int count) { this.count = count; }
}
