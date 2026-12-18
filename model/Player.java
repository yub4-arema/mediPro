package model;

import java.util.ArrayList;
import java.util.List;

public class Player {

    private int servedCount;
    private Product currentProduct;

    public void addServedCount() {
        servedCount++;
    }

    public int getServedCount() {
        return servedCount;
    }

    public Product getCurrentProduct() {
        return currentProduct;
    }

    // 容器を選択する（作成中の商品が空のときのみ）
    public boolean selectContainer(Container container) {
        if (container == null || currentProduct != null) {
            return false;
        }
        currentProduct = new Product(container, List.of(), Topping.NONE);
        return true;
    }

    // アイスを追加する（容器選択済み・トッピング未選択・最大数まで）
    public boolean addIceCream(IceCream iceCream) {
        if (iceCream == null || currentProduct == null) {
            return false;
        }
        if (currentProduct.getTopping() != Topping.NONE) {
            return false;
        }
        List<IceCream> scoops = new ArrayList<>(currentProduct.getScoops());
        if (scoops.size() >= Product.MAX_SCOOPS) {
            return false;
        }
        scoops.add(iceCream);
        currentProduct = new Product(currentProduct.getContainer(), scoops, Topping.NONE);
        return true;
    }

    // トッピングを追加する（アイス 1 個以上・トッピング未選択のときのみ）
    public boolean addTopping(Topping topping) {
        if (topping == null || topping == Topping.NONE || currentProduct == null) {
            return false;
        }
        if (!currentProduct.canServe() || currentProduct.getTopping() != Topping.NONE) {
            return false;
        }
        currentProduct = new Product(currentProduct.getContainer(), currentProduct.getScoops(), topping);
        return true;
    }

    // 作成中の商品だけをクリアする
    public void clearCurrentProduct() {
        currentProduct = null;
    }

    // スコアと作成中の商品を初期化する
    public void reset() {
        servedCount = 0;
        clearCurrentProduct();
    }
}
