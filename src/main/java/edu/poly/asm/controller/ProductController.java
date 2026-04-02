package edu.poly.asm.controller;

import edu.poly.asm.dao.ProductDAO;
import edu.poly.asm.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("product") // 1. Định nghĩa đường dẫn gốc là /product
public class ProductController {

    @Autowired
    ProductDAO dao;

    // 2. Định nghĩa đường dẫn con là /index
    // => Đường dẫn đầy đủ sẽ là: /product/index (khớp với HomeController)
    @RequestMapping("index")
    public String index(Model model, @RequestParam("p") Optional<Integer> p) {
        // Lấy sản phẩm để hiển thị (ví dụ phân trang)
        Pageable pageable = PageRequest.of(p.orElse(0), 10);
        
        // Gọi hàm tìm kiếm mới nhất mà chúng ta đã sửa ở bước trước
        List<Product> list = dao.findTop10NewArrivals(pageable);
        
        model.addAttribute("items", list);
        
        // Trả về view: product/index.html (trong thư mục templates/product)
        return "product/index"; 
    }
}