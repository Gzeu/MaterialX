package com.material.components.model;

import java.io.Serializable;

public class Event implements Serializable {

    public String email;
    public String name;
    public String location;
    public String from;
    public String to;
    public Boolean is_allday = false;
    public String timezone;

    public Event() {}

    public Event(String email, String name, String location, String from, String to, Boolean is_allday, String timezone) {
        this.email = email;
        this.name = name;
        this.location = location;
        this.from = from;
        this.to = to;
        this.is_allday = is_allday != null ? is_allday : false;
        this.timezone = timezone;
    }

}
