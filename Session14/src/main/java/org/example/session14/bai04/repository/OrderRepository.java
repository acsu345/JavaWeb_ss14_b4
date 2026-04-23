package org.example.session14.bai04.repository;



import org.example.session14.bai04.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByStatusAndExpireTimeBefore(String status, LocalDateTime time);
}
