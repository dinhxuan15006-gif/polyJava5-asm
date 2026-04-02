package edu.poly.asm.controller;

import edu.poly.asm.service.CartService; // Sử dụng service tiện ích [cite: 75]
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/cart")
public class CartController {
    @Autowired
    CartService cart; // CartService quản lý các mặt hàng trong giỏ [cite: 25]

    @RequestMapping("/view")
    public String view() {
        return "cart/view"; // Hiển thị các mặt hàng trong giỏ [cite: 27]
    }

    @RequestMapping("/add/{id}")
    public String add(@PathVariable("id") Integer id) {
        cart.add(id); // Thêm hàng vào giỏ [cite: 26]
        return "redirect:/cart/view";
    }

    @RequestMapping("/remove/{id}")
    public String remove(@PathVariable("id") Integer id) {
        cart.remove(id); // Xóa bớt hàng khỏi giỏ [cite: 29]
        return "redirect:/cart/view";
    }

    @RequestMapping("/update/{id}")
    public String update(@PathVariable("id") Integer id, @RequestParam("qty") Integer qty) {
        cart.update(id, qty); // Cập nhật số lượng [cite: 28]
        return "redirect:/cart/view";
    }

    @RequestMapping("/clear")
    public String clear() {
        cart.clear(); // Xóa sạch giỏ hàng [cite: 87]
        return "redirect:/cart/view";
    }
}