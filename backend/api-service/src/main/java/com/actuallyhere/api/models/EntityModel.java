package com.actuallyhere.api.models;

public class EntityModel {
    private String id;
    private String name;

    public EntityModel(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
