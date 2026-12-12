package com.NIT.LabTask8.model;

import com.NIT.LabTask8.validation.BeanValidator;

public class FoodOrder {

    private int orderId;
    private String customerName;
    private String foodItem;
    private double amount;

    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = BeanValidator.requirePositiveInt(orderId, "orderId");
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
    }

    public String getFoodItem() {
        return foodItem;
    }

    public void setFoodItem(String foodItem) {
        this.foodItem = BeanValidator.requireNonBlank(foodItem, "foodItem");
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = BeanValidator.requirePositiveDouble(amount, "amount");
    }

    @Override
    public String toString() {
        return "FoodOrder [orderId=" + orderId + ", customerName=" + customerName
                + ", foodItem=" + foodItem + ", amount=" + amount + "]";
    }
}
