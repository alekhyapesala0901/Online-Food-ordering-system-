package com.example.springbootcreate.service;

import com.example.springbootcreate.entity.Cart;
import com.example.springbootcreate.entity.Food;
import com.example.springbootcreate.entity.Order;
import com.example.springbootcreate.repository.CartRepository;
import com.example.springbootcreate.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;
import com.example.springbootcreate.repository.FoodRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private FoodRepository foodRepository;

    public Order placeOrder(Order order){

        Long userId = order.getUserId();

        List<Cart> cartItems = cartRepository.findByUserId(userId);

        double total = 0;

        for(Cart c : cartItems){
            Food food = foodRepository.findById(c.getFoodId()).orElseThrow();
            total += food.getPrice() * c.getQuantity();
        }

        order.setTotalAmount(total);
        order.setOrderDate(LocalDate.now());

        Order saved = orderRepository.save(order);

        cartRepository.deleteByUserId(userId);

        return saved;
    }
    public List<Order> getUserOrders(Long userId){
        return orderRepository.findByUserId(userId);
    }

}