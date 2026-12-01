package com.flashgrid.dto;

import com.flashgrid.model.SaleStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record FlashItemResponse(
        Long id,
        String title,
        Integer initialStock,
        Long availableStock,
        BigDecimal price,
        LocalDateTime startTime,
        LocalDateTime endTime,
        SaleStatus status
) {
}