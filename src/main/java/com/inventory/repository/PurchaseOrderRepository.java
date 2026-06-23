package com.inventory.repository;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;
import com.inventory.entity.PurchaseOrder;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PurchaseOrderRepository extends JpaRepository<PurchaseOrder, Long> {
    List<PurchaseOrder> findAllByUserId(Long userId);
}
