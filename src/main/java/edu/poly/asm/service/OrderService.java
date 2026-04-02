package edu.poly.asm.service;

import java.util.List;
import com.fasterxml.jackson.databind.JsonNode;
import edu.poly.asm.entity.Order;

public interface OrderService {
    Order create(JsonNode orderData); // Lưu đơn hàng từ JSON (thường dùng với AngularJS)
    Order findById(Long id);
    List<Order> findByUsername(String username); // Xem lịch sử đơn hàng
}