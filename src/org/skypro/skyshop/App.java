package org.skypro.skyshop;

import org.skypro.skyshop.Search.BestResultNotFound;
import org.skypro.skyshop.Search.SearchEngine;
import org.skypro.skyshop.Search.Searchable;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.product.SimpleProduct;

public class App {
    public static void main(String[] args) {
        ProductBasket basket = new ProductBasket();
        SimpleProduct product1 = new SimpleProduct("Молоко", 50);
        SimpleProduct product2 = new SimpleProduct("Кефир", 60);
        SimpleProduct product3 = new SimpleProduct("Ряженка", 70);
        DiscountedProduct product4 = new DiscountedProduct("Простокваша", 40, 30);
        FixPriceProduct product5 = new FixPriceProduct("Айран");
        SimpleProduct product6 = new SimpleProduct("Йогурт", 30);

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

        System.out.println("Создаем статьи товаров");

        Article product1Article = new Article(
                "Молоко",
                "Ценный пищевой продукт, содержащий более 100 питательных веществ, включая белки, жир, молочный сахар, минеральные вещества "
        );

        Article product2Article = new Article(
                "Кефир",
                "Разновидность кисломолочного напитка, получаемая из цельного или обезжиренного коровьего молока путём кисломолочного и спиртового брожения. "
        );

        Article product3Article = new Article(
                "Ряженка",
                "Кисломолочный напиток, получаемый из коровьего топлёного молока молочнокислым брожением."
        );

        Article product4Article = new Article(
                "Простокваша",
                "Кисломолочный продукт, образующийся из молока в результате молочнокислого брожения. "
        );

        Article product5Article = new Article(
                "Айран",
                "Кисломолочный напиток на основе тураха, катыка или разновидность кефира. "
        );

        System.out.println("Создание поисковика");
        SearchEngine searchEngine = new SearchEngine(20);

        System.out.println("Добавляем товары в поисковик");
        searchEngine.add(product1);
        searchEngine.add(product2);
        searchEngine.add(product3);
        searchEngine.add(product4);
        searchEngine.add(product5);

        System.out.println("Добавляем статьи");
        searchEngine.add(product1Article);
        searchEngine.add(product2Article);
        searchEngine.add(product3Article);
        searchEngine.add(product4Article);
        searchEngine.add(product5Article);

        System.out.println("В поисковый движок добавлено объектов: " + searchEngine.getCount());
        System.out.println("Емкость поискового движка: " + searchEngine.getCapacity());
        System.out.println();

        System.out.println("Демонстрация поиска");

        System.out.println("1. Поиск по слову 'молоко':===");
        Searchable[] results1 = searchEngine.search("молоко");
        printSearchResults(results1);

        System.out.println("===2. Поиск по слову 'кефир':===");
        Searchable[] results2 = searchEngine.search("кефир");
        printSearchResults(results2);

        System.out.println("===3. Поиск по слову 'ряженка':===");
        Searchable[] results3 = searchEngine.search("ряженка");
        printSearchResults(results3);

        System.out.println("===4. Поиск по слову 'простокваша':===");
        Searchable[] results4 = searchEngine.search("простокваша");
        printSearchResults(results4);

        System.out.println("===5. Поиск по слову 'айран':===");
        Searchable[] results5 = searchEngine.search("айран");
        printSearchResults(results5);

        System.out.println("===6. Поиск по слову 'фыв' (нет результатов):===");
        Searchable[] results6 = searchEngine.search("фыв");
        printSearchResults(results6);

        System.out.println(" ===Демонстрация getStringRepresentation() ===");
        System.out.println("Товар: " + product1.getStringRepresentation());
        System.out.println("Статья: " + product1Article.getStringRepresentation());

        System.out.println("=== Демонстрация ловли ошибок ===");
        try {
            Product nullName = new SimpleProduct("  ", 40);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Product wrongPrice = new SimpleProduct("Лимонад", 0);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Product wrongBasePrice = new DiscountedProduct("Арбуз", -100, 10);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            Product wrongDiscount = new DiscountedProduct("Колбаса", 100, 150);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }


        System.out.println(" 1: Поиск по названию статьи):");
        try {
            Searchable bestMatch1 = searchEngine.findBestMatch("молоко");
            System.out.println("Лучший результат: " + bestMatch1.getStringRepresentation());
            System.out.println("Тип: " + bestMatch1.getContentType());
        } catch (
                BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println(" 2: Поиск по статье):");
        try {
            Searchable bestMatch2 = searchEngine.findBestMatch("жир");
            System.out.println("Лучший результат: " + bestMatch2.getStringRepresentation());
            System.out.println("Тип: " + bestMatch2.getContentType());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println(" 3: Поиск не существующего слова :");
        try {
            Searchable bestMatch3 = searchEngine.findBestMatch("полка");
            System.out.println("Лучший результат: " + bestMatch3.getStringRepresentation());
            System.out.println("Тип: " + bestMatch3.getContentType());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void printSearchResults(Searchable[] results) {
        boolean hasResults = false;

        for (int i = 0; i < results.length; i++) {
            if (results[i] != null) {
                hasResults = true;
                System.out.println((i + 1) + ". " + results[i].getStringRepresentation());
            }
        }

        if (!hasResults) {
            System.out.println("Ничего не найдено");
        }
    }
}


