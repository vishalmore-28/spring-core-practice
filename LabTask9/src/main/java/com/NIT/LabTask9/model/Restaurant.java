package com.NIT.LabTask9.model;

import com.NIT.LabTask9.validation.BeanValidator;

public class Restaurant {

    private String restaurantId;
    private String restaurantName;
    private String location;
    private String rating;

    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = BeanValidator.requireNonBlank(restaurantId, "restaurantId");
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = BeanValidator.requireNonBlank(restaurantName, "restaurantName");
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = BeanValidator.requireNonBlank(location, "location");
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = BeanValidator.requireNonBlank(rating, "rating");
    }

    @Override
    public String toString() {
        return "Restaurant [restaurantId=" + restaurantId + ", restaurantName=" + restaurantName
                + ", location=" + location + ", rating=" + rating + "]";
    }
}
