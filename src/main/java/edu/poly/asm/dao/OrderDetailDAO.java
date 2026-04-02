package edu.poly.asm.dao;

import edu.poly.asm.entity.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface OrderDetailDAO extends JpaRepository<OrderDetail, Long> {
    // Lấy chi tiết của một đơn hàng cụ thể
    @Query("SELECT d FROM OrderDetail d WHERE d.order.id = ?1")
    List<OrderDetail> findByOrderId(Long orderId);
}