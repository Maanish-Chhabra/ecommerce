package com.manish.ecommerce.repository;

import com.manish.ecommerce.entity.Order;
import com.manish.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);
}