package org.skypro.skyshop;

import org.skypro.skyshop.Search.BestResultNotFound;
import org.skypro.skyshop.Search.SearchEngine;
import org.skypro.skyshop.Search.Searchable;
import org.skypro.skyshop.basket.ProductBasket;
import org.skypro.skyshop.product.*;
import org.skypro.skyshop.product.SimpleProduct;

import java.util.List;
import java.util.Map;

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

        System.out.println("***** Демонстрация корзины *****");

        ProductBasket basket = new ProductBasket();
        System.out.println(" Добавление продуктов в корзину");
        basket.addProduct(product1);
        basket.addProduct(product2);
        basket.addProduct(product3);
        basket.addProduct(product4);
        basket.addProduct(product5);
        basket.addProduct(product6);
        basket.addProduct(product7);

        System.out.println(" Уникальных имен товаров: " + basket.getUniqueProductNamesCount());
        System.out.println(" Всего товаров: " + basket.getTotalProductCount());


        System.out.println("Печать содержимого корзины:");
        basket.printContents();

        System.out.println(" Демонстрация метода removeProductsByName(): ");

        System.out.println(" Получение товаров по имени:");
        System.out.println(" Товары с именем 'Йогурт':");
        List<Product> yogurt = basket.getProductsByName("Йогурт");
        for (Product yogurt1 : yogurt) {
            System.out.println("   - " + yogurt1.toString());
        }
        System.out.println("   Найдено: " + yogurt.size() + " товаров");

        // Удаляем существующий продукт
        System.out.println(" Удаление всех товаров 'Йогурт':");
        List<Product> removedYogurt = basket.removeProductsByName("Йогурт");

        if (!removedYogurt.isEmpty()) {
            System.out.println(" Удаленные товары:");
            for (Product yogurt1 : removedYogurt) {
                System.out.println("   - " + yogurt1.toString());
            }
            System.out.println(" Удалено товаров: " + removedYogurt.size());
        } else {
            System.out.println(" Список пуст - товары не найдены");
        }

        System.out.println("\n   Содержимое корзины после удаления товаров:");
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

        System.out.println(" Содержимое корзины после попытки удаления несуществующего товара:");
        basket.printContents();

        System.out.println(" ***** Демонстрация поискового движка *****");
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

        System.out.println("Поиск по слову 'молока' ");
        Map<String, Searchable> results1 = searchEngine.search("молока");
        System.out.println(" Найдено результатов: " + results1.size());
        int counter = 1;
        for (Map.Entry<String, Searchable> entry : results1.entrySet()) {
            System.out.println("   " + counter + ". Имя: " + entry.getKey() +
                    " | Тип: " + entry.getValue().getContentType());
            counter++;
        }

        System.out.println("Поиск по слову 'кисломолочный' ");
        Map<String, Searchable> results2 = searchEngine.search("кисломолочный");
        System.out.println(" Найдено результатов: " + results2.size());

        counter = 1;
        for (Map.Entry<String, Searchable> entry : results2.entrySet()) {
            System.out.println("   " + counter + ". Имя: " + entry.getKey() +
                    " | Тип: " + entry.getValue().getContentType());
            counter++;
        }

        System.out.println("Поиск по несуществующему слову 'фыв' ");
        Map<String, Searchable> results3 = searchEngine.search("автомобиль");
        System.out.println(" Найдено результатов: " + results3.size());
        if (results3.isEmpty()) {
            System.out.println(" Ничего не найдено");
        }

        System.out.println(" Демонстрация обратной совместимости (searchAsList):");
        System.out.println(" Поиск по слову 'напиток' (в виде списка, отсортированного по имени):");
        List<Searchable> listResults = searchEngine.searchAsList("напиток");
        System.out.println(" Найдено результатов: " + listResults.size());

        for (int i = 0; i < listResults.size(); i++) {
            Searchable item = listResults.get(i);
            System.out.println("   " + (i + 1) + ". " + item.getStringRepresentation());
        }

        System.out.println(" Получение всех уникальных имен из корзины:");
        List<String> allProductNames = basket.getAllProductNames();
        System.out.println(" Уникальные имена товаров в корзине (отсортированные):");
        for (String name : allProductNames) {
            System.out.println("   - " + name);
        }
    }
}


