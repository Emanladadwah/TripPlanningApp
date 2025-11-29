package com.example.emanladadwah_1220719_ass1;

import java.io.Serializable;
import java.util.UUID;

public class Trip implements Serializable {
    private String id;
    private String name;
    private String destination;
    private String date;
    private double budget;
    private String type;
    private boolean packed;
    private boolean reminder;
    private String notes;
    private int imageResId;

    public Trip() { this.id = UUID.randomUUID().toString(); }

    public Trip(String name, String destination, String date, double budget, String type,
                boolean packed, boolean reminder, String notes, int imageResId) {
        this.id = UUID.randomUUID().toString();
        this.name = name;
        this.destination = destination;
        this.date = date;
        this.budget = budget;
        this.type = type;
        this.packed = packed;
        this.reminder = reminder;
        this.notes = notes;
        this.imageResId = imageResId;
    }

    // getters & setters
    public String getId(){return id;}
    public String getName(){return name;}
    public void setName(String name){this.name = name;}
    public String getDestination(){return destination;}
    public void setDestination(String destination){this.destination = destination;}
    public String getDate(){return date;}
    public void setDate(String date){this.date = date;}
    public double getBudget(){return budget;}
    public void setBudget(double budget){this.budget = budget;}
    public String getType(){return type;}
    public void setType(String type){this.type = type;}
    public boolean isPacked(){return packed;}
    public void setPacked(boolean packed){this.packed = packed;}
    public boolean isReminder(){return reminder;}
    public void setReminder(boolean reminder){this.reminder = reminder;}
    public String getNotes(){return notes;}
    public void setNotes(String notes){this.notes = notes;}
    public int getImageResId(){return imageResId;}
    public void setImageResId(int imageResId){this.imageResId = imageResId;}
}
