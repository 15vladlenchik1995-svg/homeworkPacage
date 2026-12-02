
package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {
    private Map<String,List<Product>> products = new HashMap<>();

    public void addProduct(Product product) {
        products.computeIfAbsent(product.getName(), k -> new LinkedList<>()).add(product);

    }
    public int getTotalPrice(){
        int sum = 0;
        for (List<Product> list : products.values()){
            for (Product p : list){
                sum += p.getPrice();
            }

        }
        return sum;
    }


    public boolean containsProduct(String name) {
      return products.containsKey(name);
                }

                public void printBasket() {
                    boolean hasProducts = false;
                    int specialCount = 0;
                    for (List<Product> list : products.values()){
                        for (Product t : list){
                            System.out.println(t);
                            hasProducts = true;
                            if (t.isSpecial()){
                                specialCount++;
                            }

                        }
                    }
                    if (!hasProducts){
                        System.out.println("В корзине пусто");

                    }
                    else {
                        System.out.println("Итого :"+getTotalPrice());
                        System.out.println("Специальных товаров :"+ specialCount+" штук");
                    }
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