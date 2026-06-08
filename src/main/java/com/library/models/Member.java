package com.library.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public  class  Member {
    private final IntegerProperty member_id;
    private final StringProperty surname;
    private final StringProperty name;
    private final StringProperty email;
    private final StringProperty phone;
    private final StringProperty reg_date;

    public Member(int member_id, String surname, String name, String email, String phone, String reg_date) {
        this.member_id = new SimpleIntegerProperty(member_id);
        this.surname = new SimpleStringProperty(surname);
        this.name = new SimpleStringProperty(name);
        this.email = new SimpleStringProperty(email);
        this.phone = new SimpleStringProperty(phone);
        this.reg_date = new SimpleStringProperty(reg_date);
    }

    // Getters
    public int getMemberId() {
        return member_id.get();
    }
    public int getId() {
    return member_id.get();
}
    public IntegerProperty member_idProperty() { return member_id; }

    public String getSurname() {
        return surname.get();
    }
    public StringProperty surnameProperty() { return surname; }

    public String getName() {
        return name.get();
    }
    public StringProperty nameProperty() { return name; }

    public String getEmail() {
        return email.get();
    }
    public StringProperty emailProperty() { return email; }

    public String getPhone() {
        return phone.get();
    }
    public StringProperty phoneProperty() { return phone; }

    public String getRegDate() {
        return reg_date.get();
    }
    public StringProperty reg_dateProperty() { return reg_date; }

    @Override
    public String toString() {
        return surname + "" + name;
    }
}