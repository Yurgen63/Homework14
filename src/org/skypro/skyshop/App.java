package org.skypro.skyshop;

import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.DiscountedProduct;
import org.skypro.skyshop.product.SimpleProduct;
import org.skypro.skyshop.product.FixPriceProduct;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();
        SimpleProduct product1 = new SimpleProduct( "Молоко", 50);
        SimpleProduct product2 = new SimpleProduct( "Кефир", 60);
        SimpleProduct product3 = new SimpleProduct( "Ряженка", 70);
        DiscountedProduct product4 = new DiscountedProduct( "Простокваша", 40, 30);
        FixPriceProduct product5 = new FixPriceProduct( "Айран");
        SimpleProduct product6 = new SimpleProduct( "Йогурт", 30);

        System.out.println("1. Добавление продуктов в корзину");
        basket.addProduct(product1);
        basket.addProduct(product2);
        basket.addProduct(product3);
        basket.addProduct(product4);
        basket.addProduct(product5);

        System.out.println("2. Добавление 6 продукта в корзину");
        basket.addProduct(product6);

        System.out.println("3. Получение общей стоимости корзины");
        System.out.println("Общая стоимость: " + basket.getTotalPrice());

        System.out.println("4. Печать содержимого корзины");
        basket.printBasket();

        System.out.println("5. Поиск товара, который есть в корзине");
        System.out.println("Есть ли Айран? " + basket.containsProduct("Айран"));

        System.out.println("6. Поиск товара, которого нет в корзине");
        System.out.println("Есть ли йогурт? " + basket.containsProduct("Йогурт"));

        System.out.println("7. Очистка корзины");
        basket.cleaningBasket();

        System.out.println("8. Печать содержимого корзины после чистки ");
        basket.printBasket();

        System.out.println("9. Получение общей стоимости пустой корзины");
        System.out.println("Общая стоимость: " + basket.getTotalPrice());

        System.out.println("10. Поиск товара, по имени в пустой корзине");
        System.out.println("Есть ли молоко? " + basket.containsProduct("Молоко"));
    }
}

