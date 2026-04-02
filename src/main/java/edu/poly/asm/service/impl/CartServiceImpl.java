package edu.poly.asm.service.impl;

import edu.poly.asm.dao.ProductDAO;
import edu.poly.asm.entity.Product;
import edu.poly.asm.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

import java.util.*;

@Service
@SessionScope
public class CartServiceImpl implements CartService {

    @Autowired
    private ProductDAO dao;

    // key: productId, value: quantity
    private Map<Integer, Integer> cart = new HashMap<>();

    @Override
    public void add(Integer id) {
        int qty = cart.getOrDefault(id, 0);
        cart.put(id, qty + 1);
    }

    @Override
    public void remove(Integer id) {
        cart.remove(id);
    }

    @Override
    public void clear() {
        cart.clear();
    }

    @Override
    public Collection<Product> getItems() {
        List<Product> items = new ArrayList<>();
        for (Integer id : cart.keySet()) {
            Product p = dao.findById(id).orElse(null);
            if (p != null) {
                items.add(p);
            }
        }
        return items;
    }

    @Override
    public int getCount() {
        int total = 0;
        for (int qty : cart.values()) {
            total += qty;
        }
        return total;
    }

    @Override
    public double getAmount() {
        double total = 0;
        for (Map.Entry<Integer, Integer> entry : cart.entrySet()) {
            Product p = dao.findById(entry.getKey()).orElse(null);
            if (p != null) {
                total += p.getPrice() * entry.getValue();
            }
        }
        return total;
    }

    // ===== OPTIONAL (DÙNG TRONG VIEW) =====
    public int getQuantity(Integer id) {
        return cart.getOrDefault(id, 0);
    }

    @Override
    public void update(Integer id, Integer qty) {
        if (qty <= 0) {
            cart.remove(id);
        } else {
            cart.put(id, qty);
        }
    }
}
