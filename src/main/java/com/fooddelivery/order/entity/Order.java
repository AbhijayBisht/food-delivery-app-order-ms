package com.fooddelivery.order.entity;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;

import com.fooddelivery.order.dto.FoodItemDTO;
import com.fooddelivery.order.dto.Restaurant;
import com.fooddelivery.order.dto.UserDTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("order")
public class Order {

    private Integer orderId;
    private List<FoodItemDTO> foodItemsList;
    private Restaurant restaurant;
    private UserDTO userDTO;
}
