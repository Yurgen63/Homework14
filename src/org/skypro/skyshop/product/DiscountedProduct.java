package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {

    private int basedPrice;
    private int percentDiscount;

    public DiscountedProduct(String name,  int basedPrice, int percentDiscount) {
        super(name);
        if (basedPrice <= 0) {
            throw new IllegalArgumentException("Базовая цена продукта со скидкой должна быть строго больше 0. Передано: " + basedPrice);
        }
        if (percentDiscount < 0 || percentDiscount > 100) {
            throw new IllegalArgumentException("Скидка должна быть в диапазоне от 0 до 100 включительно. Передано: " + percentDiscount);
        }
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
