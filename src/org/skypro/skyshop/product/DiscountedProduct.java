package org.skypro.skyshop.product;

public class DiscountedProduct extends Product {

    private int basedPrice;
    private int percentDiscount;

    public DiscountedProduct(String name, int basedPrice, int percentDiscount) {
        super(name);
        validateBasedPrice(basedPrice);
        validatePercentDiscount(percentDiscount);
        this.basedPrice = basedPrice;
        this.percentDiscount = percentDiscount;
    }

    private void validateBasedPrice(int basePrice) {
        if (basePrice <= 0) {
            throw new IllegalArgumentException("Базовая цена товара должна быть строго больше 0. Получено: " + basePrice);
        }
    }

    private void validatePercentDiscount(int discountPercent) {
        if (discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Процент скидки должен быть в диапазоне от 0 до 100 включительно. Получено: " + discountPercent);
        }
    }

    @Override
    public int getPrice() {
        return basedPrice * (100 - percentDiscount) / 100;
    }

    public int getBasedPrice() {
        return basedPrice;
    }

    public int getPercentDiscount() {
        return percentDiscount;
    }

    @Override
    public String toString() {
        return getName() + " со скидкой: " + getPrice() + " скидка " + percentDiscount + "%";
    }

    public boolean isSpecial() {
        return true;
    }
}
