package edu.poly.asm.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import edu.poly.asm.entity.Account;

public interface AccountDAO extends JpaRepository<Account, String> {
    // Thống kê 10 khách hàng VIP (Sửa lại Query cho chuẩn SQL)
    @Query(value = "SELECT TOP 10 a.Username, SUM(o.Amount) as Total, MIN(o.CreateDate) as MinDate, MAX(o.CreateDate) as MaxDate " +
           "FROM Accounts a JOIN Orders o ON a.Username = o.Username " +
           "GROUP BY a.Username ORDER BY Total DESC", nativeQuery = true)
    List<Object[]> getTop10Vip();
}