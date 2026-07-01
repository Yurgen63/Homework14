package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;
import java.util.stream.Collectors;

public class ProductBasket {
    private final Map<String, List<Product>> productsMap;

    public ProductBasket() {
        this.productsMap = new TreeMap<>();
    }

    public void addProduct(Product product) {
        String name = product.getName();
        productsMap.putIfAbsent(name, new ArrayList<>());
        productsMap.get(name).add(product);
    }

    public List<Product> removeProductsByName(String name) {
        List<Product> removedProducts = productsMap.remove(name);
        return removedProducts != null ? removedProducts : new ArrayList<>();
    }

    public List<Product> getProductsByName(String name) {
        return productsMap.getOrDefault(name, new ArrayList<>());
    }

    public int getTotalPrice() {
        return getAllProductsStream()
                .mapToInt(Product::getPrice)
                .sum();
    }

    private long getSpecialCount() {
        return getAllProductsStream()
                .filter(Product::isSpecial)
                .count();
    }

    public void printContents() {
        if (productsMap.isEmpty()) {
            System.out.println("в корзине пусто");
            return;
        }

        getAllProductsStream()
                .forEach(System.out::println);
        System.out.println("Итого: " + getTotalPrice());
        System.out.println("Специальных товаров: " + getSpecialCount());
    }

    private java.util.stream.Stream<Product> getAllProductsStream() {
        return productsMap.values().stream()
                .flatMap(Collection::stream);
    }

    public boolean containsProduct(String productName) {
        return productsMap.containsKey(productName);
    }

    public int getUniqueProductNamesCount() {
        return productsMap.size();
    }

    public int getTotalProductCount() {
        return (int) getAllProductsStream().count();
    }

    public void clear() {
        productsMap.clear();
    }

    public List<Product> getAllProducts() {
        return getAllProductsStream()
                .collect(Collectors.toList());
    }

    public List<String> getAllProductNames() {
        return new ArrayList<>(productsMap.keySet());
    }
}

