package com.ipos.backend.goodsreceipt.entity;

import com.ipos.backend.inventory.entity.Batch;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "goods_receipt_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoodsReceiptDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Thuộc phiếu nhập nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "goods_receipt_id", nullable = false)
    private GoodsReceipt goodsReceipt;

    // Lô hàng mới được tạo
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id", nullable = false, unique = true)
    private Batch batch;

    // Số lượng nhập
    @Column(nullable = false)
    private Integer quantity;

    // Giá nhập tại thời điểm nhập
    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal importPrice;
}
