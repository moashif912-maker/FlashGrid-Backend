package com.flashgrid.controller;

import com.flashgrid.dto.OrderResponse;
import com.flashgrid.model.FlashItem;
import com.flashgrid.model.Order;
import com.flashgrid.repository.FlashItemRepository;
import com.flashgrid.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;
    private final FlashItemRepository flashItemRepository;

    /** All orders of one user (newest first), including the item title. */
    @GetMapping
    public List<OrderResponse> getOrders(@RequestParam Long userId) {
        List<Order> orders = orderRepository.findByUserIdOrderByCreatedAtDesc(userId);

        Set<Long> itemIds = orders.stream().map(Order::getItemId).collect(Collectors.toSet());
        Map<Long, String> titles = flashItemRepository.findAllById(itemIds).stream()
                .collect(Collectors.toMap(FlashItem::getId, FlashItem::getTitle));

        return orders.stream()
                .map(o -> new OrderResponse(
                        o.getId(),
                        o.getUserId(),
                        o.getItemId(),
                        titles.getOrDefault(o.getItemId(), "Item #" + o.getItemId()),
                        o.getPrice(),
                        o.getStatus().name(),
                        o.getCreatedAt()))
                .toList();
    }
}