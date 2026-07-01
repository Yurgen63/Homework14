package org.skypro.skyshop;

import org.skypro.skyshop.Search.SearchEngine;
import org.skypro.skyshop.Search.Searchable;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
            System.out.println("   " + counter + ". \"" + item.getName() + "\" (длина: " + item.getName().length() + " симв.) - " + item.getContentType());
            counter++;
        }

        System.out.println("Поиск по слову 'ряженка' ");
        Set<Searchable> results2 = searchEngine.search("ряженка");
        System.out.println("Найдено результатов: " + results2.size());

        counter = 1;
        for (Searchable item : results2) {
            System.out.println("   " + counter + ". \"" + item.getName() + "\" (длина: " + item.getName().length() + " симв.) - " + item.getContentType());
            counter++;
        }

        System.out.println("Демонстрация корзины ");
        ProductBasket basket = new ProductBasket();
        basket.addProduct(product1);
        basket.addProduct(product2);
        basket.addProduct(product3);
        basket.addProduct(product4);
        basket.addProduct(product5);
        basket.addProduct(product6);
        System.out.println("Уникальных имен товаров: " + basket.getUniqueProductNamesCount());
        System.out.println("Всего товаров: " + basket.getTotalProductCount());

        System.out.println("Печать содержимого корзины:");
        basket.printContents();

        System.out.println("Проверка методов корзины:");
        System.out.println("Общая стоимость: " + basket.getTotalPrice() + " руб.");
        System.out.println("Содержит 'Кефир': " + basket.containsProduct("Кефир"));
        System.out.println("Содержит 'Хлеб': " + basket.containsProduct("Хлеб"));

        System.out.println("Получение всех товаров:");
        List<Product> allProducts = basket.getAllProducts();
        System.out.println("Всего товаров в корзине: " + allProducts.size());
        System.out.println("Первые 3 товара в корзине:");
        allProducts.stream().limit(3).forEach(p -> System.out.println("   - " + p.getName()));

        System.out.println("Удаление товаров по имени:");
        System.out.println("Удаляем 'Кефир':");
        List<Product> removed = basket.removeProductsByName("Кефир");
        System.out.println("Удалено товаров: " + removed.size());

        System.out.println("Содержимое корзины после удаления:");
        basket.printContents();

        System.out.println("Сортировка товаров по цене:");
        basket.getAllProducts().stream()
                .sorted((p1, p2) -> Integer.compare(p2.getPrice(), p1.getPrice()))
                .limit(3)
                .forEach(p -> System.out.println("   " + p.getName() + ": " + p.getPrice() + " руб."));

        System.out.println("Фильтр товаров дешевле 55 руб.:");
        long expensiveCount = basket.getAllProducts().stream()
                .filter(p -> p.getPrice() < 55)
                .count();
        System.out.println("Товаров дешевле 55 руб.: " + expensiveCount);

        System.out.println("Группировка товаров по типу (Special/Regular):");
        basket.getAllProducts().stream()
                .collect(Collectors.groupingBy(
                        p -> p.isSpecial() ? "Специальные" : "Обычные",
                        Collectors.counting()
                ))
                .forEach((type, count) -> System.out.println("   " + type + ": " + count));

    }
}


