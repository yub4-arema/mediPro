package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Product {
    public static final int MIN_SCOOPS = 1;
    public static final int MAX_SCOOPS = 3;

    private String container;
    private final List<IceCream> scoops = new ArrayList<>();
    private String topping;

    public String getContainer() {
        return container;
    }

    public boolean setContainer(String container) {
        if (container == null || container.isBlank()) {
            return false;
        }
        this.container = container;
        return true;
    }

    public List<IceCream> getScoops() {
        return Collections.unmodifiableList(scoops);
    }

    public boolean addScoop(IceCream scoop) {
        if (scoop == null) {
            return false;
        }
        if (container == null || container.isBlank()) {
            return false;
        }
        scoops.add(scoop);
        return true;
    }

    public String getTopping() {
        return topping;
    }

    public boolean setTopping(String topping) {
        if (container == null || container.isBlank() || scoops.isEmpty()) {
            return false;
        }
        this.topping = topping;
        return true;
    }

    public boolean canServe() {
        if (container == null || container.isBlank()) {
            return false;
        }
        int count = scoops.size();
        return count >= MIN_SCOOPS && count <= MAX_SCOOPS;
    }
}