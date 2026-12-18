package model;

import java.awt.Color;
import java.util.Objects;

public class IceCream {

    public enum Taste {
        CHOCO,
        VANILLA
    }

    private final Taste taste;
    private final Color color;

    public IceCream(Taste taste, Color color) {
        this.taste = Objects.requireNonNull(taste, "taste");
        this.color = Objects.requireNonNull(color, "color");
    }

    public Taste getTaste() {
        return taste;
    }

    public Color getColor() {
        return color;
    }
}
