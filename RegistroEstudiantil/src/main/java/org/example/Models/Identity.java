package org.example.Models;

import java.util.UUID;

public class Identity {
    private String id;

    public Identity() {
        id =  UUID.randomUUID().toString();
    }

    public String getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = null;
    }

}
