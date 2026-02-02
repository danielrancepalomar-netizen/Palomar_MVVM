package com.example.mvvm;

public class FoodItems {

    private int image;
    private String name;
    private String rating;
    private String count;

    public FoodItems(int image, String name, String rating, String count) {
        this.image = image;
        this.name = name;
        this.rating = rating;
        this.count = count;
    }

    public int getImage() { return image; }
    public String getName() { return name; }
    public String getRating() { return rating; }
    public String getCount() { return count; }
}
