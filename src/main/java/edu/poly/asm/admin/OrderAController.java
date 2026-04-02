package edu.poly.asm.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import edu.poly.asm.dao.OrderDAO;
import edu.poly.asm.entity.Order;

@Controller
@RequestMapping("/admin/order")
public class OrderAController {
    @Autowired
    OrderDAO dao; //

    @RequestMapping("/index")
    public String index(Model model) {
        Order item = new Order();
        model.addAttribute("item", item);
        model.addAttribute("items", dao.findAll()); //
        return "admin/order"; //
    }

    @RequestMapping("/edit/{id}")
    public String edit(Model model, @PathVariable("id") Long id) {
        Order item = dao.findById(id).orElse(new Order()); //
        model.addAttribute("item", item);
        model.addAttribute("items", dao.findAll());
        return "admin/order";
    }

    @PostMapping("/update")
    public String update(Order item, RedirectAttributes params) {
        dao.save(item); //
        params.addFlashAttribute("message", "Cập nhật đơn hàng thành công!");
        return "redirect:/admin/order/index";
    }

    @RequestMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id, RedirectAttributes params) {
        try {
            dao.deleteById(id); //
            params.addFlashAttribute("message", "Xóa đơn hàng thành công!");
        } catch (Exception e) {
            params.addFlashAttribute("message", "Không thể xóa đơn hàng có chi tiết!");
        }
        return "redirect:/admin/order/index";
    }
}