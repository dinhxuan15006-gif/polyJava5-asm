package edu.poly.asm.admin;

import edu.poly.asm.dao.ProductDAO;
import edu.poly.asm.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/product")
public class ProductAController {
    @Autowired
    ProductDAO dao;

    @RequestMapping("/index")
    public String index(Model model) {
        Product item = new Product();
        model.addAttribute("item", item);
        model.addAttribute("items", dao.findAll()); //
        return "admin/product";
    }

    @PostMapping("/create")
    public String create(Product item, RedirectAttributes params) {
        dao.save(item); //
        params.addFlashAttribute("message", "Thêm sản phẩm mới thành công!");
        return "redirect:/admin/product/index";
    }

    @PostMapping("/update")
    public String update(Product item, RedirectAttributes params) {
        dao.save(item); //
        params.addFlashAttribute("message", "Cập nhật sản phẩm thành công!");
        return "redirect:/admin/product/index";
    }

    @RequestMapping("/delete/{id}")
    public String delete(@PathVariable("id") Integer id, RedirectAttributes params) {
        try {
            dao.deleteById(id); //
            params.addFlashAttribute("message", "Xóa sản phẩm thành công!");
        } catch (Exception e) {
            // Lỗi này thường do sản phẩm đã nằm trong OrderDetails
            params.addFlashAttribute("message", "Không thể xóa sản phẩm đã được đặt mua!");
        }
        return "redirect:/admin/product/index";
    }

    @RequestMapping("/edit/{id}")
    public String edit(Model model, @PathVariable("id") Integer id) {
        Product item = dao.findById(id).orElse(new Product()); //
        model.addAttribute("item", item);
        model.addAttribute("items", dao.findAll());
        return "admin/product";
    }
}