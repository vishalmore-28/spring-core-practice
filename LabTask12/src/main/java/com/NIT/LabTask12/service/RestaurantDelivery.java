package com.NIT.LabTask12.service;

public class RestaurantDelivery implements FoodDeliveryService {

    @Override
    public String deliverFood() {
        return "Food delivered using Restaurant Delivery";
    }
}
