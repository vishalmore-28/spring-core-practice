package com.NIT.LabTask6.model;

import com.NIT.LabTask6.validation.CollectionValidator;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

public class Restaurant {

    private ArrayList<String> menuItems;
    private LinkedHashSet<String> availableCuisines;
    private Map<String, String> itemPrices;
    private List<String> deliveryAreas;

    public ArrayList<String> getMenuItems() {
        return menuItems;
    }

    public void setMenuItems(ArrayList<String> menuItems) {
        this.menuItems = new ArrayList<>(CollectionValidator.requireNonEmptyList(menuItems, "menuItems"));
    }

    public LinkedHashSet<String> getAvailableCuisines() {
        return availableCuisines;
    }

    public void setAvailableCuisines(LinkedHashSet<String> availableCuisines) {
        this.availableCuisines = new LinkedHashSet<>(
                CollectionValidator.requireNonEmptySet(availableCuisines, "availableCuisines"));
    }

    public Map<String, String> getItemPrices() {
        return itemPrices;
    }

    public void setItemPrices(Map<String, String> itemPrices) {
        this.itemPrices = CollectionValidator.requireNonEmptyMap(itemPrices, "itemPrices");
    }

    public List<String> getDeliveryAreas() {
        return deliveryAreas;
    }

    public void setDeliveryAreas(List<String> deliveryAreas) {
        this.deliveryAreas = CollectionValidator.requireNonEmptyList(deliveryAreas, "deliveryAreas");
    }

    @Override
    public String toString() {
        return "Restaurant [menuItems=" + menuItems + ", availableCuisines=" + availableCuisines
                + ", itemPrices=" + itemPrices + ", deliveryAreas=" + deliveryAreas + "]";
    }
}
