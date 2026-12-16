package com.ipos.backend.inventory.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "batches")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Batch {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "batch_id")
    private Long id;

    // Mã lô hàng
    @Column(unique = true, nullable = false, length = 50)
    private String batchCode;

    // Sản phẩm thuộc lô hàng
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Ngày sản xuất
    @Column(name = "manufactured_date")
    private LocalDate manufacturedDate;

    // Hạn sử dụng
    @Column(name = "expiry_date")
    private LocalDate expiryDate;

    // Số lượng sản phẩm đang được trưng bày trên kệ
    @Min(0)
    @Column(nullable = false, name = "shelf_quantity")
    private Integer shelfQuantity = 0;

    // Số lượng sản phẩm còn trong kho
    @Min(0)
    @Column(nullable = false, name = "stock_quantity")
    private Integer stockQuantity = 0;
}

