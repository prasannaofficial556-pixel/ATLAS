package com.example.Atlas.entity;

import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "TotalSale")
public class TSEntity{
    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    int price;
    int name;
    int qty;

    public int getName() {
        return name;
    }

    public void setName(int name) {
        this.name = name;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }
}
