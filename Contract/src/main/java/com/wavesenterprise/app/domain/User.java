package com.wavesenterprise.app.domain;

public class User {
    String name;
    int age;
    String password;
    String address;
    int balance;


    public User(String name, int age, String password, String address, int balance){
        this.address = address;
        this.name = name;
        this.age = age;
        this.password = password;
        this.balance = balance;
    }

    public User(){}

    public int getBalance() {
        return balance;
    }

    public void setBalance(int balance) {
        this.balance = balance;
    }
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
