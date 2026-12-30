package com.example.trivia;

public class Item {
    String name;

    private int image;


    public Item(String n, int i) {
        this.name = n;
        this.image = i;
    }
    public Item() {

    }

    public String getName() {
        return name;
    }


    public int getImage() {
        return image;
    }

    public void setName(String name) {
        this.name = name;
    }



    public void setImage(int image) {
        this.image = image;
    }
}
