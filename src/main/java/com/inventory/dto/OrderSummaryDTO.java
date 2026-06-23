package com.inventory.dto;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.util.List;

@Data @AllArgsConstructor
public class OrderSummaryDTO {
    private double totalSpent;
    private List<String> purchasedItems;
}