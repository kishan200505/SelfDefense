package com.example.selfdefense;

public class Resource {
    private String name;
    private String type; // "phone" or "website"
    private String value; // Phone number or URL

    public Resource(String name, String type, String value) {
        this.name = name;
        this.type = type;
        this.value = value;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getValue() {
        return value;
    }
}