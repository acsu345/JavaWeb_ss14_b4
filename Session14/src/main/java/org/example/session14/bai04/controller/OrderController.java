package org.example.session14.bai04.controller;

import org.example.session14.bai04.service.OrderService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping("/checkout")
    public String checkout(@RequestParam Long productId,
                           @RequestParam int quantity) {
        return service.checkout(productId, quantity);
    }

    @PostMapping("/pay/{id}")
    public String pay(@PathVariable Long id) {
        service.completePayment(id);
        return "Thanh toán thành công";
    }
}
