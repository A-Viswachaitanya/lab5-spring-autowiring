package com.college.entity;

import org.springframework.stereotype.Component;

@Component
public class Certification {
    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDateOfCompletion() { return dateOfCompletion; }
    public void setDateOfCompletion(String dateOfCompletion) { this.dateOfCompletion = dateOfCompletion; }

    @Override
    public String toString() {
        return "Certification [ID=" + id + ", Name=" + name + ", Date=" + dateOfCompletion + "]";
    }
}
