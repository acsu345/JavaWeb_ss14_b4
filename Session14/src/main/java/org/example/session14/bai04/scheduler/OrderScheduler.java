package org.example.session14.bai04.scheduler;


import org.example.session14.bai04.model.Order;
import org.example.session14.bai04.model.Product;
import org.example.session14.bai04.repository.OrderRepository;
import org.example.session14.bai04.repository.ProductRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
public class OrderScheduler {

    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;

    public OrderScheduler(OrderRepository orderRepository,
                          ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
    }

    @Scheduled(fixedRate = 60000) // mỗi 60s
    @Transactional
    public void releaseExpiredOrders() {

        List<Order> expiredOrders =
                orderRepository.findByStatusAndExpireTimeBefore(
                        "PENDING", LocalDateTime.now());

        for (Order order : expiredOrders) {

            Product product = productRepository
                    .findById(order.getProductId())
                    .orElse(null);

            // Nếu product bị xóa → bỏ qua
            if (product != null) {
                product.setStock(product.getStock() + order.getQuantity());
                productRepository.save(product);
            }

            order.setStatus("CANCELLED");
            orderRepository.save(order);
        }
    }
}