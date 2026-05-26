package com.astro.paramjyotika.Modal;

public class Astro_Modal {

    String text;

    int images;

    public Astro_Modal(String text, int images) {
        this.text = text;
        this.images = images;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public int getImages() {
        return images;
    }

    public void setImages(int images) {
        this.images = images;
    }
}
