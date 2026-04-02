package edu.poly.asm.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import edu.poly.asm.dao.AccountDAO;
import edu.poly.asm.dao.ProductDAO;

@Controller
@RequestMapping("/admin/report")
public class ReportAController {
    @Autowired
    ProductDAO pDao;
    @Autowired
    AccountDAO aDao;

    @RequestMapping("/revenue")
    public String revenue(Model model) {
        //
        model.addAttribute("data", pDao.getRevenueByCategory());
        return "admin/report/revenue"; // Sửa đường dẫn nếu file html nằm trong admin/report
    }

    @RequestMapping("/vip")
    public String vip(Model model) {
        //
        model.addAttribute("vips", aDao.getTop10Vip());
        return "admin/report/vip"; // Sửa đường dẫn cho thống nhất
    }
}