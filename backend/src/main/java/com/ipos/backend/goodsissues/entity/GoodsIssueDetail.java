package com.ipos.backend.goodsissues.entity;

import com.ipos.backend.inventory.entity.Batch;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "goods_issue_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoodsIssueDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Thuộc phiếu xuất kho nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "goods_issue_id", nullable = false)
    private GoodsIssue goodsIssue;

    // Xuất hàng từ lô nào
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "batch_id", nullable = false)
    private Batch batch;

    // Số lượng xuất
    @Column(nullable = false)
    private Integer quantity;
}
