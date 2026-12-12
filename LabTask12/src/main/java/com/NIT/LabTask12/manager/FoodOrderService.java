package com.NIT.LabTask12.manager;

import com.NIT.LabTask12.service.FoodDeliveryService;
import com.NIT.LabTask12.validation.BeanValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;

public class FoodOrderService {

    private FoodDeliveryService foodDeliveryService;

    @Autowired
    @Qualifier("zomatoDelivery")
    public void setFoodDeliveryService(FoodDeliveryService foodDeliveryService) {
        this.foodDeliveryService = BeanValidator.requireNonNull(foodDeliveryService, "foodDeliveryService");
    }

    public String deliverOrder() {
        return BeanValidator.requireNonNull(foodDeliveryService, "foodDeliveryService").deliverFood();
    }
}
