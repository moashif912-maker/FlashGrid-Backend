package com.flashgrid.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record OrderResponse(
        Long orderId,
        Long userId,
        Long itemId,
        String itemTitle,
        BigDecimal price,
        String status,
        LocalDateTime createdAt
) {
}