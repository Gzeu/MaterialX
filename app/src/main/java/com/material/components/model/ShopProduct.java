package com.material.components.model;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class ShopProduct {

    public int image;
    @Nullable
    public Drawable imageDrw;
    @NonNull
    public String title;
    @NonNull
    public String price;

    public ShopProduct() {
    }

}
