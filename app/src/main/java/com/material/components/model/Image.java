package com.material.components.model;

import android.graphics.drawable.Drawable;

public class Image {

    public int image;
    public Drawable imageDrw;
    public String name;
    public String brief;
    public Integer counter = null;

    // Geometry cache to reduce GC pressure during animations
    private float cachedOffset = -1f;
    private float cachedDimension = -1f;

    public float getCachedOffset() {
        return cachedOffset;
    }

    public void setCachedOffset(float offset) {
        this.cachedOffset = offset;
    }

    public float getCachedDimension() {
        return cachedDimension;
    }

    public void setCachedDimension(float dimension) {
        this.cachedDimension = dimension;
    }

}
