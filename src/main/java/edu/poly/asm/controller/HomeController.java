package edu.poly.asm.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
    
    // Khi người dùng vào localhost:8081, code này sẽ chạy
    @RequestMapping("/") 
    public String index() {
        // Chuyển hướng người dùng sang trang danh sách sản phẩm
        // (Bạn cần thay đổi "/product/index" bằng đường dẫn thật trong ProductController của bạn)
        return "redirect:/product/index"; 
    }
}