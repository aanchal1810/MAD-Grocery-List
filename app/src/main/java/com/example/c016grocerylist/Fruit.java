package com.example.c016grocerylist;

public class Fruit {
    private String name;
    private int imageResId;


    public Fruit(String name, int imageResId) {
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

