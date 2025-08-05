package com.example.phone;

public class Item {

    private String name;
    private int iconResId; // Resource ID for the image this @drawable/ic_launcher_foreground



    public Item(String name, int iconResId) {
        this.name = name;
        this.iconResId = iconResId;

    }

    public String getName() {
        return name;
    }

    public int getIconResId() {
        return iconResId;
    }



}
