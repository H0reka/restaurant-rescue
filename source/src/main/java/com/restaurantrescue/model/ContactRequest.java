package com.restaurantrescue.model;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

public class ContactRequest {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Phone is required")
    @Pattern(regexp = "^[+]?[0-9]{10,15}$", message = "Invalid phone number format")
    private String phone;

    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Restaurant name is required")
    private String restaurantName;

    private String currentRevenue;

    private String message;

    // Constructors
    public ContactRequest() {}

    public ContactRequest(String name, String phone, String email, String restaurantName, String currentRevenue, String message) {
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.restaurantName = restaurantName;
        this.currentRevenue = currentRevenue;
        this.message = message;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }

    public String getCurrentRevenue() { return currentRevenue; }
    public void setCurrentRevenue(String currentRevenue) { this.currentRevenue = currentRevenue; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    @Override
    public String toString() {
        return "ContactRequest{" +
                "name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", restaurantName='" + restaurantName + '\'' +
                ", currentRevenue='" + currentRevenue + '\'' +
                ", message='" + message + '\'' +
                '}';
    }
}
