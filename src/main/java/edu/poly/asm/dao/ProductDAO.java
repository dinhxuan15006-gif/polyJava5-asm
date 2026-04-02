package edu.poly.asm.dao;

import edu.poly.asm.entity.Product;
import edu.poly.asm.entity.Report;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface ProductDAO extends JpaRepository<Product, Integer> {
    
    // Tìm sản phẩm theo loại
    @Query("SELECT p FROM Product p WHERE p.category.id = ?1")
    List<Product> findByCategoryId(String cid);

    // Tìm kiếm phân trang theo tên sản phẩm
    @Query("SELECT p FROM Product p WHERE p.name LIKE ?1")
    Page<Product> findAllByNameLike(String keywords, Pageable pageable);

    // Thống kê doanh thu theo loại hàng
    @Query("SELECT new edu.poly.asm.entity.Report(p.category.name, SUM(p.price), COUNT(p), MAX(p.price), MIN(p.price), AVG(p.price)) " +
           "FROM Product p GROUP BY p.category.name")
    List<Report> getRevenueByCategory();
    
    // --- ĐÃ SỬA ---
    // Vì entity Product thiếu trường 'createDate', ta sắp xếp theo 'id' giảm dần
    // (ID tự tăng nên ID lớn nhất = mới nhất)
    @Query("SELECT p FROM Product p ORDER BY p.id DESC")
    List<Product> findTop10NewArrivals(Pageable pageable);
}