
package com.smartretail;

import com.smartretail.model.User;
import com.smartretail.model.Customer;
import com.smartretail.model.Administrator;

public class UserTest {

    public static void main(String[] args) {

        // Create a Customer object
        Customer customer = new Customer(
                101,
                "Fatima",
                "fatima@example.com",
                500.00,
                "Black");

        // Create an Administrator object
        Administrator admin = new Administrator(
                201,
                "Sarah",
                "sarah@example.com",
                "EMP001");

        // Store both objects using the parent class reference
        User[] users = { customer, admin };

        // Display their profiles
        for (User user : users) {
            System.out.println("--------------------");
            user.displayProfile();
        }
    }
}
