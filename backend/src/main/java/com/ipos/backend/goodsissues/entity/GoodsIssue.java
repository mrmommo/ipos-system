package com.ipos.backend.goodsissues.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "goods_issues")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class GoodsIssue {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Mã phiếu xuất kho
    @Column(unique = true, nullable = false, length = 50, name = "goods_issue_code")
    private String goodsIssueCode;

    // Thời gian tạo phiếu
    @Column(nullable = false, name = "created_at")
    private LocalDateTime createdAt;

    // Loại xuất kho
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GoodsIssueType type;

    // Lý do xuất kho
    private String reason;

    // Trạng thái phiếu
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GoodsIssueStatus status;

    // Một phiếu xuất có nhiều chi tiết
    @OneToMany(
            mappedBy = "goodsIssue",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<GoodsIssueDetail> details = new ArrayList<>();
}
