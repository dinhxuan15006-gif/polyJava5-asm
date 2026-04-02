package edu.poly.asm.config;

import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import edu.poly.asm.entity.Account;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        HttpSession session = request.getSession();
        Account user = (Account) session.getAttribute("user");

        // 1. Chưa đăng nhập
        if (user == null) {
            response.sendRedirect("/account/login");
            return false;
        }

        // 2. Không phải ADMIN
        if (!Boolean.TRUE.equals(user.getAdmin())) {
            response.sendRedirect("/home/index");
            return false;
        }

        return true;
    }
}
