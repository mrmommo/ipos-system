package com.ipos.backend.product;

import com.ipos.backend.inventory.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product,Long> {
    Optional<Product> findByProductCode(String productCode);    // quét barcode
    boolean existsByProductCode(String productCode);
    boolean existsByProductCodeAndIdNot(String productCode, Long id);
    List<Product> findByProductNameContainingIgnoreCase(String keyword);
    List<Product> findByActiveTrue();

}
