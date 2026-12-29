
package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {
    private Map<String,List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        products.computeIfAbsent(product.getName(), k -> new LinkedList<>()).add(product);

    }
    public int getTotalPrice(){
        return products.values().stream()
                .flatMap(Collection :: stream)
                .mapToInt(Product :: getPrice)
                .sum();
    }


    public boolean containsProduct(String name) {
      return products.containsKey(name);
                }


    public void printBasket() {
        if (products.isEmpty()) {
            System.out.println("В корзине пусто");
            return;
        }
        products.values().stream()
                .flatMap(Collection::stream)
                .forEach(System.out::println);
        System.out.println("Итого :" + getTotalPrice());
        System.out.println("Специальных товаров :" + getSpecialCount() + " штук");
    }

    private long getSpecialCount() {
        return products.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
    }

    public void clearBasket() {
        products.clear();
    }


    public List<Product> removeProductsByName(String name) {
        List<Product> removed = products.remove(name);
        if (removed == null) {
            return new LinkedList<>();
        }
        return removed;
    }


}