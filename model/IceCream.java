package model;

public class IceCream {

    public enum Taste {
        CHOCO,
        VANILLA
    }

    private final Taste taste;

    public IceCream(Taste taste) {
        this.taste = taste;
    }

    public Taste getTaste() {
        return taste;
    }
}
