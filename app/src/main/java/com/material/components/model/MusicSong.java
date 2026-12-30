package com.material.components.model;

import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;

public class MusicSong {

    public int image;
    @Nullable
    public Drawable imageDrw;
    @Nullable
    public String title;
    @Nullable
    public String brief;

    public MusicSong() {}

    public MusicSong(int image, @Nullable String title, @Nullable String brief) {
        this.image = image;
        this.title = title;
        this.brief = brief;
    }

}
