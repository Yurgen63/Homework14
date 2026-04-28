package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {

    private int basedPrice;
    private int percentDiscount;

    public DiscountedProduct(String name,  int basedPrice, int percentDiscount) {
        super(name);
        this.basedPrice = basedPrice;
        this.percentDiscount = percentDiscount;
    }

    @Override
    public int getPrice() {
        int discountAmount = (basedPrice * percentDiscount) / 100;
        return basedPrice - discountAmount;
    }

    @Override
    public String toString() {
        return getName() + " со скидкой: " + getPrice() + " скидка " + percentDiscount + "%";
    }

    public boolean isSpecial(){
        return true;
    }
}
