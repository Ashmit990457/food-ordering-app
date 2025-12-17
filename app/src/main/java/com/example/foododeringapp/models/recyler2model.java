package com.example.foododeringapp.models;

public class recyler2model {
    int image;
    String name,price,orderid;

    public recyler2model() {
    }

    public int getImage() {
        return image;
    }

    public void setImage(int image) {
        this.image = image;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getOrderid() {
        return orderid;
    }

    public void setOrderid(String orderid) {
        this.orderid = orderid;
    }

    public recyler2model(int image, String name, String price, String orderid) {
        this.image = image;
        this.name = name;
        this.price = price;
        this.orderid = orderid;
    }
}
