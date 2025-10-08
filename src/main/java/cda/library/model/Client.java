package cda.library.model;

import java.time.LocalDate;
import java.sql.Date;

public class Client {
    private int id;
    private String firstname;
    private String lastname;
    private String email;
    private String phone;
    private LocalDate created_at;

    public Client() {
    }

    public Client(int id, String firstname, String lastname, String email, String phone, LocalDate created_at) {
        this.id = id;
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
        this.phone = phone;
        this.created_at = created_at;
    }

    public int getId() {
        return id;
    }

    public String getFirstname() {
        return firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDate getCreated_at() {
        return created_at;
    }

    public Date getCreated_at_date() {
        return Date.valueOf(created_at);
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setCreated_at(LocalDate created_at) {
        this.created_at = created_at;
    }

    @Override
    public String toString() {
        return firstname + " " + lastname;
    }
}

