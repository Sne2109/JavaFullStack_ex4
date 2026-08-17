package com.exceptionhandling;

public class UserRegistration {

    public static void registerUser(String username, String userCountry)
            throws InvalidCountryException {

        if (!userCountry.equals("India")) {

            throw new InvalidCountryException(
                    "User Outside India cannot be registered"
            );

        } else {

            System.out.println("User registration done successfully");
        }
    }

    public static void main(String[] args) {
    	System.out.println("URK23CS1134");

        try {

            registerUser("Mickey", "US");

        } catch (InvalidCountryException e) {

            System.out.println(e.getMessage());
        }
        try {

            registerUser("Mickey", "India");

        } catch (InvalidCountryException e) {

            System.out.println(e.getMessage());
        }
    }
}