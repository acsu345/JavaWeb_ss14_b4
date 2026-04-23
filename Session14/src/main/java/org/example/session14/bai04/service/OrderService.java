package org.example.session14.bai04.service;

import org.example.session14.bai04.model.Order;
import org.example.session14.bai04.model.Product;
import org.example.session14.bai04.repository.OrderRepository;
import org.example.session14.bai04.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderService(ProductRepository productRepository,
                        OrderRepository orderRepository) {
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public String checkout(Long productId, int quantity) {

        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Sản phẩm không tồn tại"));

        if (product.getStock() < quantity) {
            throw new RuntimeException("Không đủ hàng");
        }

        // Trừ kho
        product.setStock(product.getStock() - quantity);

        // Tạo order
        Order order = new Order();
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setStatus("PENDING");
        order.setExpireTime(LocalDateTime.now().plusMinutes(15));

        productRepository.save(product);
        orderRepository.save(order);

        return "Đã giữ hàng 15 phút";
    }

    @Transactional
    public void completePayment(Long orderId) {

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order không tồn tại"));

        if (!order.getStatus().equals("PENDING")) {
            throw new RuntimeException("Order không hợp lệ");
        }

        order.setStatus("PAID");
        orderRepository.save(order);
    }
}
