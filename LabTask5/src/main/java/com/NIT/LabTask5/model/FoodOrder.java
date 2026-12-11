package com.NIT.LabTask5.model;

import com.NIT.LabTask5.validation.BeanValidator;

/**
 * FoodOrder bean receiving a DeliveryPartner collaborator via Spring XML byName autowiring.
 */
public class FoodOrder {

    private String orderId;
    private String foodName;
    private DeliveryPartner deliveryPartner;

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = BeanValidator.requireNonBlank(orderId, "orderId");
    }

    public String getFoodName() {
        return foodName;
    }

    public void setFoodName(String foodName) {
        this.foodName = BeanValidator.requireNonBlank(foodName, "foodName");
    }

    public DeliveryPartner getDeliveryPartner() {
        return deliveryPartner;
    }

    public void setDeliveryPartner(DeliveryPartner deliveryPartner) {
        this.deliveryPartner = BeanValidator.requireNonNull(deliveryPartner, "deliveryPartner");
    }

    @Override
    public String toString() {
        return "FoodOrder [orderId=" + orderId + ", foodName=" + foodName + ", deliveryPartner=" + deliveryPartner + "]";
    }
}
