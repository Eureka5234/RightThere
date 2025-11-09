package com.example.casper.jnuexperiment2025;

import java.io.Serializable;

public class Book implements Serializable {
    private String title;
    private int coverResourceId;
    private double price;

    public Book(String title, int coverResourceId, double price) {
        this.title = title;
        this.coverResourceId = coverResourceId;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public int getCoverResourceId() {
        return coverResourceId;
    }

    public double getPrice() {
        return price;
    }

    // 可选：添加setter方法以便在编辑时修改属性
    public void setTitle(String title) {
        this.title = title;
    }

    public void setCoverResourceId(int coverResourceId) {
        this.coverResourceId = coverResourceId;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    // 可选：重写toString方法便于调试
    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", coverResourceId=" + coverResourceId +
                '}';
    }
}
