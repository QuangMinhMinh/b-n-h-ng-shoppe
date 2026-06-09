/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Nguyen Le Quang Minh
 */

import java.util.HashMap;

public class Cart {

    private HashMap<String, CartItem> items = new HashMap<>();

    public HashMap<String, CartItem> getItems() {
        return items;
    }

    public void add(CartItem item) {

        String id = item.getProduct().getProductId();

        if (items.containsKey(id)) {
            CartItem old = items.get(id);
            old.setQuantity(old.getQuantity() + item.getQuantity());
        } else {
            items.put(id, item);
        }
    }

    public void update(String id, int quantity) {
        if (items.containsKey(id)) {
            items.get(id).setQuantity(quantity);
        }
    }

    public void remove(String id) {
        items.remove(id);
    }

    public int getTotal() {
        int total = 0;
        for (CartItem item : items.values()) {
            total += item.getProduct().getDiscountedPrice() * item.getQuantity();
        }
        return total;
    }
}