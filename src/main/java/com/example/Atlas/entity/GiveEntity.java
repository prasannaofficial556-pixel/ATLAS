package com.example.Atlas.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "Give")
public class GiveEntity {

    public double getAmountToGive() {
        return amountToGive;
    }

    public void setAmountToGive(double amountToGive) {
        this.amountToGive = amountToGive;
    }

    public String getPersonName() {
        return personName;
    }

    public void setPersonName(String personName) {
        this.personName = personName;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    @Id
    private String id;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    private String password;

    private String personName;
    private double amountToGive;

}