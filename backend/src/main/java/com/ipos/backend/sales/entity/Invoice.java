package com.ipos.backend.sales.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "invoices")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Invoice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Mã hóa đơn
    @Column(unique = true, nullable = false, length = 50, name = "invoice_code")
    private String invoiceCode;

    // Thời gian tạo hóa đơn
    @Column(name = "created_at")
    private LocalDateTime createdAt;

    // Tổng tiền hóa đơn
    @Column(nullable = false, precision = 18, scale = 2, name = "total_amount")
    private BigDecimal totalAmount;

    // Trạng thái hóa đơn
    private String status;

    // Một hóa đơn có nhiều chi tiết hóa đơn
    @OneToMany(
            mappedBy = "invoice",
            cascade = CascadeType.ALL
    )
    private List<InvoiceDetail> details = new ArrayList<>();
}
