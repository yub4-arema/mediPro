package model;

import java.awt.Color;

public class IceCream {
    private final String name;
    private final Color color;

    public IceCream(String name, Color color) {
        this.name = name;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public Color getColor() {
        return color;
    }
    public boolean isValid() {
        return name != null && !name.isBlank() && color != null;
    }
}