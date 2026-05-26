package com.astro.paramjyotika.Modal;

public class User_Modal {

    String data_name;

    int data_img;

    public String getData_name() {
        return data_name;
    }

    public void setData_name(String data_name) {
        this.data_name = data_name;
    }

    public int getData_img() {
        return data_img;
    }

    public void setData_img(int data_img) {
        this.data_img = data_img;
    }

    public User_Modal(String data_name, int data_img) {
        this.data_name = data_name;
        this.data_img = data_img;
    }
}
