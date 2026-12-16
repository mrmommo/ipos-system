package com.ipos.backend.inventory.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.Nationalized;

import java.math.BigDecimal;

@Entity  // mapping với một bảng trong database
@Table(name = "products")  // class này ánh xạ tới bảng tên products.
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id   // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // gen giá trị cho khóa chính
    @Column(name = "product_id")
    private Long productId;

    @Column(unique = true, nullable = false, length = 50, name = "barcode")
    private String productCode;      // mã SP / barcode

    @Nationalized
    @Column(nullable = false, name = "product_name")
    private String productName;

    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal price;        // giá bán

    @Nationalized
    private String unit;             // đơn vị: cái, hộp, kg...

    private Boolean active = true;   // còn bán hay ngừng bán


}
