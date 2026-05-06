package com.address.book.dto;

import com.address.book.enums.*;

import java.util.*;

public class AddressBook {

    String name;
    Gender gender;
    Date birthday;

    public AddressBook(String name, Gender gender, Date birthday){
        this.name = name;
        this.gender = gender;
        this.birthday = birthday;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public void setBirthday(Date birthday) {
        this.birthday = birthday;
    }

    public String getName() {
        return name;
    }

    public Gender getGender() {
        return gender;
    }

    public Date getBirthday() {
        return birthday;
    }

    @Override
    public String toString() {
        return "AddressBook{" +
                "name='" + name + '\'' +
                ", gender='" + gender + '\'' +
                ", birthday=" + birthday +
                '}';
    }
}
