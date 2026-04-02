package edu.poly.asm.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import edu.poly.asm.dao.AccountDAO;
import edu.poly.asm.entity.Account;

@Controller
@RequestMapping("/admin/account")
public class AccountAController {

    @Autowired
    AccountDAO dao;

    @GetMapping("/index")
    public String index(Model model) {
        Account item = new Account();
        model.addAttribute("item", item);
        model.addAttribute("items", dao.findAll());
        return "admin/account";
    }

    @PostMapping("/create")
    public String create(Account item, RedirectAttributes params) {

        if (dao.existsById(item.getUsername())) {
            params.addFlashAttribute("message", "Username đã tồn tại!");
            return "redirect:/admin/account/index";
        }

        dao.save(item);
        params.addFlashAttribute("message", "Thêm tài khoản thành công!");
        return "redirect:/admin/account/index";
    }
}
