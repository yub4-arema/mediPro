package model;

import java.awt.Color;

public class IceCream {

    public enum Taste {
        CHOCO,
        VANILLA
    }

    private final Taste taste;
    private final Color color;

    public IceCream(Taste taste, Color color) {
        this.taste = taste;
        this.color = color;
    }

    public Taste getTaste() {
        return taste;
    }

    public Color getColor() {
        return color;
    }
}
