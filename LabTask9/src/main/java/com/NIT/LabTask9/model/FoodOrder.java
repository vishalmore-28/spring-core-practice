package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class FoodOrder {

    private String orderId;
    private String customerName;
    private String foodName;
    private String quantity;
    private Double totalPrice;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = BeanValidator.requireNonBlank(orderId, "orderId");
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = BeanValidator.requireNonBlank(foodName, "foodName");
    }

    public String getQuantity() {
        return quantity;
    }

    public void setQuantity(String quantity) {
        this.quantity = BeanValidator.requireNonBlank(quantity, "quantity");
    }

    public Double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(Double totalPrice) {
        this.totalPrice = BeanValidator.requireNonNegativeDouble(totalPrice, "totalPrice");
    }

    @Override
    public String toString() {
        return "FoodOrder [orderId=" + orderId + ", customerName=" + customerName
                + ", foodName=" + foodName + ", quantity=" + quantity
                + ", totalPrice=" + totalPrice + "]";
    }
}
