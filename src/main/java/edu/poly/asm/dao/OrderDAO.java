package edu.poly.asm.dao;

import edu.poly.asm.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface OrderDAO extends JpaRepository<Order, Long> {
    // Liệt kê các đơn hàng của một người dùng cụ thể
    // Lưu ý: 'account.username' phải khớp với tên biến trong Entity Order
    @Query("SELECT o FROM Order o WHERE o.account.username = ?1 ORDER BY o.createDate DESC")
    List<Order> findByUsername(String username);
}