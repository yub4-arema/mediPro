package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

// 商品 1 つ分。作成後は変更できない（変更したいときは新しい Product を作る）
public class Product {
    public static final int MIN_SCOOPS = 1;
    public static final int MAX_SCOOPS = 3;

    private final Container container;
    private final List<IceCream> scoops;
    private final Topping topping;

    // topping が null のときは NONE として扱う
    public Product(Container container, List<IceCream> scoops, Topping topping) {
        this.container = Objects.requireNonNull(container, "container");
        Objects.requireNonNull(scoops, "scoops");
        if (scoops.size() > MAX_SCOOPS) {
            throw new IllegalArgumentException("scoops must be at most " + MAX_SCOOPS);
        }
        this.scoops = List.copyOf(scoops);
        this.topping = topping == null ? Topping.NONE : topping;
    }

    public Container getContainer() {
        return container;
    }

    public List<IceCream> getScoops() {
        return scoops;
    }

    public Topping getTopping() {
        return topping;
    }

    public boolean canServe() {
        return scoops.size() >= MIN_SCOOPS;
    }

    // アイスの順番は問わない（チョコバニラ = バニラチョコ）
    private List<IceCream.Taste> sortedTastes() {
        List<IceCream.Taste> tastes = new ArrayList<>();
        for (IceCream scoop : scoops) {
            tastes.add(scoop.getTaste());
        }
        tastes.sort(Comparator.naturalOrder());
        return Collections.unmodifiableList(tastes);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Product other)) {
            return false;
        }
        return container == other.container
                && topping == other.topping
                && sortedTastes().equals(other.sortedTastes());
    }

    @Override
    public int hashCode() {
        return Objects.hash(container, topping, sortedTastes());
    }
}
