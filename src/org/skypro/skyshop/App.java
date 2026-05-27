package org.skypro.skyshop;

import org.skypro.skyshop.Search.BestResultNotFound;
import org.skypro.skyshop.Search.SearchEngine;
import org.skypro.skyshop.Search.Searchable;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.List;

public class App {
    public static void main(String[] args) {
        SimpleProduct product1 = new SimpleProduct("Молоко", 50);
        SimpleProduct product2 = new SimpleProduct("Кефир", 60);
        SimpleProduct product3 = new SimpleProduct("Ряженка", 70);
        DiscountedProduct product4 = new DiscountedProduct("Простокваша", 40, 30);
        FixPriceProduct product5 = new FixPriceProduct("Айран");
        SimpleProduct product6 = new SimpleProduct("Йогурт", 30);
        SimpleProduct product7 = new SimpleProduct("Йогурт", 35);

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

        System.out.println("***** Демонстрация корзины с использованием списка *****");

        ProductBasket basket = new ProductBasket();
        System.out.println(" Добавление продуктов в корзину");
        basket.addProduct(product1);
        basket.addProduct(product2);
        basket.addProduct(product3);
        basket.addProduct(product4);
        basket.addProduct(product5);
        basket.addProduct(product6);
        basket.addProduct(product7);

        System.out.println("В корзине теперь: " + basket.getProductCount() + " товаров");

        System.out.println("Печать содержимого корзины:");
        basket.printContents();

        System.out.println("\n Демонстрация метода removeProductsByName(): ");

        System.out.println("Удаление продукта 'Йогурт':");
        List<Product> removedProducts = basket.removeProductsByName("Йогурт");

        if (!removedProducts.isEmpty()) {
            System.out.println("Удаленные продукты:");
            for (Product product : removedProducts) {
                System.out.println(" - " + product.toString());
            }
            System.out.println("Удалено товаров: " + removedProducts.size());
        } else {
            System.out.println("Список пуст - товары не найдены");
        }

        System.out.println("Содержимое корзины после удаления:");
        basket.printContents();

        System.out.println("Удаление несуществующего продукта 'Хлеб':");
        List<Product> removedProducts2 = basket.removeProductsByName("Хлеб");

        if (!removedProducts2.isEmpty()) {
            System.out.println("Удаленные продукты:");
            for (Product product : removedProducts2) {
                System.out.println(" - " + product.toString());
            }
        } else {
            System.out.println("Список пуст - товары не найдены");
        }

        System.out.println("\n Содержимое корзины после попытки удаления несуществующего товара:");
        basket.printContents();

        System.out.println("\n *****Демонстрация поискового движка с использованием списка *****");
        SearchEngine searchEngine = new SearchEngine(20);

        System.out.println("Добавляем товары в поисковик");
        searchEngine.add(product1);
        searchEngine.add(product2);
        searchEngine.add(product3);
        searchEngine.add(product4);
        searchEngine.add(product5);
        searchEngine.add(product6);
        searchEngine.add(product7);

        System.out.println("Добавляем статьи");
        searchEngine.add(product1Article);
        searchEngine.add(product2Article);
        searchEngine.add(product3Article);
        searchEngine.add(product4Article);
        searchEngine.add(product5Article);

        System.out.println("В поисковый движок добавлено объектов: " + searchEngine.getCount());
        System.out.println("Емкость поискового движка: " + searchEngine.getAllSearchables() + "\n");
        System.out.println();

        System.out.println("Демонстрация поиска");

        System.out.println("Поиск по слову 'молоко' ");
        List<Searchable> results1 = searchEngine.search("молоко");
        System.out.println("Найдено результатов: " + results1.size());
        for (int i = 0; i < results1.size(); i++) {
            System.out.println("   " + (i + 1) + ". " + results1.get(i).getStringRepresentation());
        }

        System.out.println("Поиск по слову 'кефир' ");
        List<Searchable> results2 = searchEngine.search("кефир");
        System.out.println("Найдено результатов: " + results1.size());
        for (int i = 0; i < results2.size(); i++) {
            System.out.println("   " + (i + 1) + ". " + results2.get(i).getStringRepresentation());
        }

        System.out.println("Поиск по слову 'ряженка' ");
        List<Searchable> results3 = searchEngine.search("ряженка");
        System.out.println("Найдено результатов: " + results1.size());
        for (int i = 0; i < results3.size(); i++) {
            System.out.println("   " + (i + 1) + ". " + results3.get(i).getStringRepresentation());
        }

        System.out.println("Поиск по слову 'фыв' (нет результатов) ");
        List<Searchable> results4 = searchEngine.search("фыв");
        System.out.println("   Найдено результатов: " + results4.size());
        if (results4.isEmpty()) {
            System.out.println("   Ничего не найдено");
        }

        System.out.println("\n Тестирование метода findBestMatch():");

        System.out.println("Поиск лучшего результата для 'Кисломолочный':");
        try {
            Searchable bestMatch = searchEngine.findBestMatch("Кисломолочный");
            System.out.println("Лучший результат: " + bestMatch.getStringRepresentation());
        } catch (BestResultNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n *****  Работа с большим количеством товаров *****");

        ProductBasket largeBasket = new ProductBasket();

        for (int i = 1; i <= 13; i++) {
            largeBasket.addProduct(new SimpleProduct("Товар " + i, 10 * i));
        }

        System.out.println("В корзину добавлено " + largeBasket.getProductCount() + " товаров");
        System.out.println("Общая стоимость: " + largeBasket.getTotalPrice() + " руб.");

        System.out.println("\n Удаление товаров с 1 по 3:");
        int totalRemoved = 0;
        for (int i = 1;  i <= 3; i++) {
            List<Product> removed = largeBasket.removeProductsByName("Товар " + i);
            totalRemoved += removed.size();
        }
        System.out.println("Удалено товаров: " + totalRemoved);
        System.out.println("Осталось товаров: " + largeBasket.getProductCount());
        System.out.println("Новая общая стоимость: " + largeBasket.getTotalPrice() + " руб.");
    }
}


