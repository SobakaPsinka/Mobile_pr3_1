package com.example.pr3_1;

public class WeddingItem {
    private String name;
    private int imageResId;

    public WeddingItem(String name, int imageResId) {
        this.name = name;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public int getImageResId() {
        return imageResId;
    }
}