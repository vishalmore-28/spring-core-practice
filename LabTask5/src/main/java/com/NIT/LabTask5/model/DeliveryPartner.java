package com.NIT.LabTask5.model;

import com.NIT.LabTask5.validation.BeanValidator;

/**
 * DeliveryPartner dependency bean autowired by name into FoodOrder.
 */
public class DeliveryPartner {

    private String partnerId;
    private String partnerName;

    public String getPartnerId() {
        return partnerId;
    }

    public void setPartnerId(String partnerId) {
        this.partnerId = BeanValidator.requireNonBlank(partnerId, "partnerId");
    }

    public String getPartnerName() {
        return partnerName;
    }

    public void setPartnerName(String partnerName) {
        this.partnerName = BeanValidator.requireNonBlank(partnerName, "partnerName");
    }

    @Override
    public String toString() {
        return "DeliveryPartner [partnerId=" + partnerId + ", partnerName=" + partnerName + "]";
    }
}
