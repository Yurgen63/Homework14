package org.skypro.skyshop;

import org.skypro.skyshop.Search.SearchEngine;
import org.skypro.skyshop.Search.Searchable;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.product.SimpleProduct;
import java.util.List;
import java.util.Set;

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
                "Полезный напиток, ценный пищевой продукт, содержащий более 100 питательных веществ, включая белки, жир, молочный сахар, минеральные вещества "
        );

        Article product2Article = new Article(
                "Кефир",
                "Разновидность кисломолочного напитка, получаемая из цельного или обезжиренного коровьего молока путём кисломолочного и спиртового брожения. "
        );

        Article product3Article = new Article(
                "Ряженка",
                "Кисломолочный напиток, получаемый из коровьего топлёного молока путём кисломолочного брожением."
        );

        Article product4Article = new Article(
                "Простокваша",
                "Кисломолочный продукт, образующийся из молока в результате кисломолочного брожения. "
        );

        Article product5Article = new Article(
                "Айран",
                "Кисломолочный напиток на основе тураха, катыка или разновидность кефира. "
        );

        System.out.println(" ***** Демонстрация поискового движка *****");
        SearchEngine searchEngine = new SearchEngine(20);

        System.out.println("Добавляем товары в поисковик");
        searchEngine.add(product1);
        searchEngine.add(product2);
        searchEngine.add(product3);
        searchEngine.add(product4);
        searchEngine.add(product4);
        searchEngine.add(product5);
        searchEngine.add(product6);
        searchEngine.add(product7);
        searchEngine.add(product7);

        System.out.println("Добавляем статьи");
        searchEngine.add(product1Article);
        searchEngine.add(product2Article);
        searchEngine.add(product3Article);
        searchEngine.add(product3Article);
        searchEngine.add(product4Article);
        searchEngine.add(product5Article);
        searchEngine.add(product5Article);

        System.out.println("В поисковый движок добавлено объектов: " + searchEngine.getCount());
        System.out.println("Дубликаты не были добавлены");

        System.out.println("Демонстрация поиска");

        System.out.println("Поиск по слову 'кефир' ");
        Set<Searchable> results1 = searchEngine.search("кефир");
        System.out.println("   Найдено результатов: " + results1.size());

        int counter = 1;
        for (Searchable item : results1) {
            String name = item.getName();
            System.out.println("   " + counter + ". \"" + name + "\" (длина: " + name.length() + " симв.) - " + item.getContentType());
            counter++;
        }

        System.out.println("Поиск по слову 'ряженка' ");
        Set<Searchable> results2 = searchEngine.search("ряженка");
        System.out.println("   Найдено результатов: " + results2.size());

        counter = 1;
        for (Searchable item : results2) {
            String name = item.getName();
            System.out.println("   " + counter + ". \"" + name + "\" (длина: " + name.length() + " симв.) - " + item.getContentType());
            counter++;
        }

        System.out.println("Поиск по слову 'напиток' :");
        Set<Searchable> results3 = searchEngine.search("напиток");
        System.out.println(" Найдено результатов: " + results3.size());

        counter = 1;
        for (Searchable item : results3) {
            String name = item.getName();
            System.out.println("   " + counter + ". \"" + name + "\" (длина: " + name.length() + " симв.) - " + item.getContentType());

            if (item.getContentType().equals("ARTICLE")) {
                String content = item.getSearchTerm();
                if (content.length() > 60) {
                    System.out.println("      " + content.substring(0, 60) + "...");
                }
            }
            counter++;
        }

        // Часть 3: Демонстрация equals/hashCode
        System.out.println(" Демонстрация работы equals/hashCode ");

        System.out.println(" Проверка equals для продуктов:");
        Product milk1 = new SimpleProduct("Молоко", 100);
        Product milk2 = new SimpleProduct("Молоко", 80);
        Product milk3 = new SimpleProduct("Молоко пастеризованное", 70);

        System.out.println(" milk1.equals(milk2): " + milk1.equals(milk2) + " (должно быть true - одинаковые имена)");
        System.out.println(" milk1.equals(milk3): " + milk1.equals(milk3) + " (должно быть false - разные имена)");

        System.out.println("Проверка equals для статей:");
        Article article1 = new Article("Заголовок", "Текст статьи");
        Article article2 = new Article("Заголовок", "Другой текст");
        Article article3 = new Article("Другой заголовок", "Текст статьи");

        System.out.println(" article1.equals(article2): " + article1.equals(article2) + " (должно быть true - одинаковые заголовки)");
        System.out.println(" article1.equals(article3): " + article1.equals(article3) + " (должно быть false - разные заголовки)");

        System.out.println("Проверка hashCode:");
        System.out.println(" hashCode(milk1): " + milk1.hashCode());
        System.out.println(" hashCode(milk2): " + milk2.hashCode() + " (должен быть одинаковым)");
        System.out.println(" hashCode(milk3): " + milk3.hashCode() + " (должен отличаться)");


        System.out.println(" Проверка обратной совместимости корзины ");

        ProductBasket basket = new ProductBasket();
        basket.addProduct(product1);
        basket.addProduct(product2);
        basket.addProduct(product3);
        basket.addProduct(product4);

        System.out.println("Содержимое корзины:");
        basket.printContents();

    }
}


