package com.ipos.backend.inventory;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<InventoryLot, Long> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<InventoryLot> findForUpdateById(Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<InventoryLot> findByIdInOrderByIdAsc(Collection<Long> ids);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    List<InventoryLot> findByProductIdAndQuantityGreaterThanOrderByExpiryDateAscIdAsc(
            Long productId, BigDecimal quantity);

    List<InventoryLot> findByProductId(Long productId);

    List<InventoryLot> findByExpiryDateBefore(LocalDate date);

    List<InventoryLot> findByExpiryDateBetween(LocalDate from, LocalDate to);


}
