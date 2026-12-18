package model;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private static final int MAX_SCOOPS = 3;

    private int servedCount;
    private Product currentProduct;

    public Player() {
        servedCount = 0;
        currentProduct = null;
    }

    public void addServedCount() {
        servedCount++;
    }

    public int getServedCount() {
        return servedCount;
    }

    public Product getCurrentProduct() {
        return currentProduct;
    }

    // 容器を選択する（作成中の商品が空のときのみ受け付ける）
    public boolean selectContainer(String container) {
        if (container == null || container.isBlank() || currentProduct != null) {
            return false;
        }
        currentProduct = new Product(container, new ArrayList<>(), null);
        return true;
    }

    // アイスを追加する（容器選択済み・トッピング未選択・最大3個まで）
    public boolean addIceCream(IceCream iceCream) {
        if (iceCream == null || currentProduct == null) {
            return false;
        }
        if (currentProduct.getTopping() != null) {
            return false;
        }
        List<IceCream> currentScoops = currentProduct.getScoops();
        if (currentScoops.size() >= MAX_SCOOPS) {
            return false;
        }
        List<IceCream> updatedScoops = new ArrayList<>(currentScoops);
        updatedScoops.add(iceCream);
        currentProduct = new Product(
                currentProduct.getContainer(),
                updatedScoops,
                currentProduct.getTopping()
        );
        return true;
    }

    // トッピングを追加する（容器選択済み・アイス1個以上・トッピング未選択のときのみ）
    public boolean addTopping(String topping) {
        if (topping == null || topping.isBlank() || currentProduct == null) {
            return false;
        }
        if (currentProduct.getScoops().isEmpty() || currentProduct.getTopping() != null) {
            return false;
        }
        currentProduct = new Product(
                currentProduct.getContainer(),
                currentProduct.getScoops(),
                topping
        );
        return true;
    }

    // 作成中の商品だけをクリアする（受け渡し後など）
    public void clearCurrentProduct() {
        currentProduct = null;
    }

    // スコアと作成中の商品を初期化する
    public void reset() {
        servedCount = 0;
        clearCurrentProduct();
    }
}
