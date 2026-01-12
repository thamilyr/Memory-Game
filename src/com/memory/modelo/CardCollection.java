package com.memory.modelo;

import java.util.List;

public class CardCollection {

    private String name;
    private List<String> contents;

    public CardCollection() {}

    public CardCollection(String name, List<String> contents) {
        this.name = name;
        this.contents = contents;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getContents() {
        return contents;
    }

    public void setContents(List<String> contents) {
        this.contents = contents;
    }
}
