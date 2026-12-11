package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Product {
    private final String container;
    private final List<IceCream> scoops;
    private final String topping;

    public Product(String container, List<IceCream> scoops, String topping) {
        this.container = container;
        this.scoops = scoops == null ? new ArrayList<>() : new ArrayList<>(scoops);
        this.topping = topping;
    }

    public String getContainer() {
        return container;
    }

    public List<IceCream> getScoops() {
        return Collections.unmodifiableList(scoops);
    }

    public String getTopping() {
        return topping;
    }
}