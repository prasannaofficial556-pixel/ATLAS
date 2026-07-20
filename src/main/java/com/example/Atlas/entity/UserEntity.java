package com.example.Atlas.entity;


import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection = "users")
public class UserEntity {

    String name;
    int num;
    int age;
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


}
