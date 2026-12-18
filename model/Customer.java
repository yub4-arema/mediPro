package model;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Customer {
    private static final Random RANDOM = new Random();

    private final Product order;

    public Customer(Product order) {
        this.order = order;
    }

    // ランダムな注文を持つお客さんを作る
    public static Customer createRandom() {
        Container[] containers = Container.values();
        Topping[] toppings = Topping.values();
        IceCream.Taste[] tastes = IceCream.Taste.values();

        int scoopCount = Product.MIN_SCOOPS
                + RANDOM.nextInt(Product.MAX_SCOOPS - Product.MIN_SCOOPS + 1);
        List<IceCream> scoops = new ArrayList<>();
        for (int i = 0; i < scoopCount; i++) {
            IceCream.Taste taste = tastes[RANDOM.nextInt(tastes.length)];
            scoops.add(new IceCream(taste, Color.WHITE));
        }
        return new Customer(new Product(
                containers[RANDOM.nextInt(containers.length)],
                scoops,
                toppings[RANDOM.nextInt(toppings.length)]));
    }

    public Product getOrder() {
        return order;
    }

    public boolean matches(Product servedProduct) {
        return servedProduct != null && order.equals(servedProduct);
    }
}
