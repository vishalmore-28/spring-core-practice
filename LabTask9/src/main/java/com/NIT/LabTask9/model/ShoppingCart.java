package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class ShoppingCart {

    private String cartId;
    private String customerName;
    private Double totalAmount;

    public String getCartId() {
        return cartId;
    }

    public void setCartId(String cartId) {
        this.cartId = BeanValidator.requireNonBlank(cartId, "cartId");
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = BeanValidator.requireNonBlank(customerName, "customerName");
    }

    public Double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = BeanValidator.requireNonNegativeDouble(totalAmount, "totalAmount");
    }

    @Override
    public String toString() {
        return "ShoppingCart [cartId=" + cartId + ", customerName=" + customerName
                + ", totalAmount=" + totalAmount + "]";
    }
}
