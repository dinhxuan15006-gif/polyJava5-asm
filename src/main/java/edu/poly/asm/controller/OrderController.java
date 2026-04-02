package edu.poly.asm.controller;

import edu.poly.asm.dao.OrderDAO;
import edu.poly.asm.entity.Account;
import edu.poly.asm.entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/order")
public class OrderController {
    @Autowired
    OrderDAO orderDao;
    @Autowired
    HttpSession session;

    @RequestMapping("/checkout")
    public String checkout() {
        return "order/check-out"; //
    }

    @RequestMapping("/list")
    public String list(Model model) {
        // Lấy username từ user đang đăng nhập trong session
        Account user = (Account) session.getAttribute("user");
        if (user != null) {
            model.addAttribute("orders", orderDao.findByUsername(user.getUsername())); //
        }
        return "order/list";
    }

    @RequestMapping("/detail/{id}")
    public String detail(Model model, @PathVariable("id") Long id) {
        // An toàn hơn .get()
        orderDao.findById(id).ifPresent(order -> model.addAttribute("order", order));
        return "order/detail";
    }
}