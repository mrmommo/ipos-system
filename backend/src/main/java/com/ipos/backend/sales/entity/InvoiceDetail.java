package com.ipos.backend.sales.entity;

import com.ipos.backend.inventory.entity.Batch;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "invoice_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class InvoiceDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Chi tiết thuộc về hóa đơn nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "invoice_id", nullable = false)
    private Invoice invoiceId;

    // Sản phẩm được xuất từ lô nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id", nullable = false)
    private Batch batch;

    // Số lượng sản phẩm bán
    @Column(nullable = false)
    private Integer quantity;

    // Giá bán tại thời điểm lập hóa đơn
    @Column(nullable = false, precision = 18, scale = 2, name = "unit_price")
    private BigDecimal unitPrice;

    // Thành tiền = quantity * unitPrice
    @Column(nullable = false, precision = 18, scale = 2)
    private BigDecimal subtotal;
}
