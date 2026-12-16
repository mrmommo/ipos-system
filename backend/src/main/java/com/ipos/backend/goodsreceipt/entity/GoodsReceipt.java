package com.ipos.backend.goodsreceipt.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "goods_receipts")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoodsReceipt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "goods_receipt_id")
    private Long id;

    // Mã phiếu nhập kho
    @Column(unique = true, nullable = false, length = 50, name = "goods_receipt_code")
    private String goodsReceiptCode;

    // Thời gian tạo phiếu
    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    // Tên nhà cung cấp
    @Column(name = "supplier")
    private String supplierName;

    // Ghi chú
    private String note;

    // Trạng thái phiếu nhập
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GoodsReceiptStatus status;

    // Một phiếu nhập có nhiều chi tiết
    @OneToMany(
            mappedBy = "goodsReceipt",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<GoodsReceiptDetail> details = new ArrayList<>();
}
