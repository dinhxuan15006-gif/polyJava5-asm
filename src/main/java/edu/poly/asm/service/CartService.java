package edu.poly.asm.service;

import java.util.Collection;

import edu.poly.asm.entity.Product;

public interface CartService {
    void add(Integer id);
    void remove(Integer id);
    void update(Integer id, Integer qty);
    void clear();
    Collection<Product> getItems();
    int getCount();
    double getAmount();
     
}