package edu.poly.asm.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import edu.poly.asm.dao.AccountDAO;
import edu.poly.asm.entity.Account;
import jakarta.servlet.http.HttpSession;

@Controller
public class AccountController {
    @Autowired
    AccountDAO dao;
    @Autowired
    HttpSession session;

    @GetMapping("/auth/login")
    public String login() {
        return "account/login";
    }

    @PostMapping("/auth/login")
    public String login(Model model, 
                        @RequestParam("username") String username, 
                        @RequestParam("password") String password) {
        // Sử dụng findById an toàn hơn
        return dao.findById(username).map(user -> {
            if (!user.getPassword().equals(password)) {
                model.addAttribute("message", "Sai mật khẩu!");
                return "account/login";
            }
            session.setAttribute("user", user); // Lưu user vào session
            String uri = (String) session.getAttribute("secureUri");
            if (uri != null) {
                session.removeAttribute("secureUri");
                return "redirect:" + uri;
            }
            return "redirect:/home/index";
        }).orElseGet(() -> {
            model.addAttribute("message", "Tài khoản không tồn tại!");
            return "account/login";
        });
    }

    @RequestMapping("/auth/logout")
    public String logout() {
        session.removeAttribute("user"); // Xóa session
        return "redirect:/home/index";
    }

    // Bổ sung: Hiển thị trang cập nhật hồ sơ
    @GetMapping("/account/edit-profile")
    public String editProfile(Model model) {
        Account user = (Account) session.getAttribute("user");
        model.addAttribute("item", user);
        return "account/edit-profile";
    }
}