package com.material.components.model;

import android.graphics.drawable.Drawable;

public class Inbox {

    public int id;
    public Integer image = null;
    public Drawable imageDrw;
    public String from;
    public String email;
    public String message;
    public String date;
    public int color = -1;

    public Inbox() {}

    public Inbox(int id, Integer image, Drawable imageDrw, String from, String email, String message, String date, int color) {
        this.id = id;
        this.image = image;
        this.imageDrw = imageDrw;
        this.from = from;
        this.email = email;
        this.message = message;
        this.date = date;
        this.color = color;
    }
}
