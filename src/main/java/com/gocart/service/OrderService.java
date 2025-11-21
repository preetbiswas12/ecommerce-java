package com.gocart.service;

import com.gocart.entity.Order;
import com.gocart.entity.User;
import com.gocart.repository.OrderRepository;
import com.gocart.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public Optional<Order> getOrderById(String id) {
        return orderRepository.findById(id);
    }

    public List<Order> getOrdersByUserId(String userId) {
        return orderRepository.findByUser_Id(userId);
    }

    public List<Order> getOrdersByStoreId(String storeId) {
        return orderRepository.findByStore_Id(storeId);
    }

    public List<Order> getOrdersByUserIdOrStoreOwnerId(String userId) {
        return orderRepository.findByUserIdOrStoreOwnerId(userId);
    }

    public Order createOrder(Order order) {
        if (order.getId() == null || order.getId().isEmpty()) {
            order.setId(UUID.randomUUID().toString());
        }

        // Ensure user exists
        if (!userRepository.existsById(order.getUserId())) {
            User newUser = new User();
            newUser.setId(order.getUserId());
            newUser.setName("");
            newUser.setEmail("");
            newUser.setImage("");
            newUser.setCart("{}");
            userRepository.save(newUser);
        }

        if (order.getStatus() == null) {
            order.setStatus(com.gocart.entity.OrderStatus.ORDER_PLACED);
        }
        if (order.getIsPaid() == null) {
            order.setIsPaid(false);
        }
        if (order.getIsCouponUsed() == null) {
            order.setIsCouponUsed(false);
        }
        if (order.getCoupon() == null) {
            order.setCoupon("{}");
        }

        return orderRepository.save(order);
    }

    public Order updateOrder(String id, Order orderDetails) {
        return orderRepository.findById(id).map(order -> {
            if (orderDetails.getTotal() != null) {
                order.setTotal(orderDetails.getTotal());
            }
            if (orderDetails.getStatus() != null) {
                order.setStatus(orderDetails.getStatus());
            }
            if (orderDetails.getIsPaid() != null) {
                order.setIsPaid(orderDetails.getIsPaid());
            }
            if (orderDetails.getPaymentMethod() != null) {
                order.setPaymentMethod(orderDetails.getPaymentMethod());
            }
            if (orderDetails.getIsCouponUsed() != null) {
                order.setIsCouponUsed(orderDetails.getIsCouponUsed());
            }
            if (orderDetails.getCoupon() != null) {
                order.setCoupon(orderDetails.getCoupon());
            }
            return orderRepository.save(order);
        }).orElseThrow(() -> new RuntimeException("Order not found"));
    }

    public void deleteOrder(String id) {
        orderRepository.deleteById(id);
    }
}
