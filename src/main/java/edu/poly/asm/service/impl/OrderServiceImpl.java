package edu.poly.asm.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.poly.asm.dao.OrderDAO;
import edu.poly.asm.dao.OrderDetailDAO;
import edu.poly.asm.entity.Order;
import edu.poly.asm.entity.OrderDetail;
import edu.poly.asm.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired OrderDAO odao;
    @Autowired OrderDetailDAO ddao;

    @Override
    public Order create(JsonNode orderData) {
        ObjectMapper mapper = new ObjectMapper();
        
        // 1. Chuyển Json thành Entity Order và lưu
        Order order = mapper.convertValue(orderData, Order.class);
        odao.save(order);
        
        // 2. Chuyển danh sách chi tiết từ Json và lưu
        List<OrderDetail> details = mapper.convertValue(orderData.get("orderDetails"), 
            new com.fasterxml.jackson.core.type.TypeReference<List<OrderDetail>>() {})
            .stream().peek(d -> d.setOrder(order)).collect(Collectors.toList());
        ddao.saveAll(details);
        
        return order;
    }

    @Override
    public Order findById(Long id) {
        return odao.findById(id).orElse(null);
    }

    @Override
    public List<Order> findByUsername(String username) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findByUsername'");
    }
}