package models;

public record UserRegistrationData(
        String name,
        String email,
        String title,
        String password,
        String birthDay,
        int birthMonth,
        String birthYear,
        boolean newsletterPreference,
        boolean specialOffersPreference,
        String firstName,
        String lastName,
        String company,
        String address,
        String country,
        String state,
        String city,
        String zipcode,
        String mobileNumber
) {}
