package com.NIT.ClassTask.service;

import com.NIT.ClassTask.validation.BeanValidator;

public class GPay implements IPayment {

    private String qrCode;
    private String name;

    public String getQrCode() {
        return qrCode;
    }

    public void setQrCode(String qrCode) {
        this.qrCode = BeanValidator.requireNonBlank(qrCode, "qrCode");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = BeanValidator.requireNonBlank(name, "name");
    }

    @Override
    public boolean verifyPayment() {
        return qrCode != null && qrCode.startsWith("QR#") && name != null && !name.isBlank();
    }

    @Override
    public String processPayment(double amount) {
        double validAmount = BeanValidator.requirePositiveAmount(amount);
        if (!verifyPayment()) {
            throw new IllegalStateException("GPay QR verification failed");
        }
        return "Paid Rs." + validAmount + " via GPay [" + name + ", " + qrCode + "]";
    }

    @Override
    public String toString() {
        return "GPay [qrCode=" + qrCode + ", name=" + name + "]";
    }
}
