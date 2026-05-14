package org.skypro.skyshop.product;

public class SimpleProduct extends Product {
    private int price;

    public SimpleProduct(String name, int price) {
        super(name);
        if (price <= 0) {
            throw new IllegalArgumentException("Цена простого продукта должна быть строго больше 0. Передано: " + price);
        }
        this.price = price;
    }

    @Override
    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return " Товар " + getName() + " стоимость = " + price;
    }

    public boolean isSpecial() {
        return false;
    }
}
