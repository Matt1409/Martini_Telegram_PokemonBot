package org.example.Altro;

import java.util.List;

public class Pokemon {
    public String name;
    public String type;
    public String imageUrl;
    public List<String> abilities;

    public Pokemon(String name, String type, String imageUrl, List<String> abilities) {
        this.name = name;
        this.type = type;
        this.imageUrl = imageUrl;
        this.abilities = abilities;
    }
}
