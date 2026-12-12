package com.NIT.LabTask12.manager;

import com.NIT.LabTask12.service.DeliveryService;
import com.NIT.LabTask12.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class DeliveryManager {

    private DeliveryService deliveryService;

    @Autowired
    @Qualifier("droneDelivery")
    public void setDeliveryService(DeliveryService deliveryService) {
        this.deliveryService = BeanValidator.requireNonNull(deliveryService, "deliveryService");
    }

    public String dispatchOrder() {
        return BeanValidator.requireNonNull(deliveryService, "deliveryService").deliverProduct();
    }
}
