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
) {
    public static  UserRegistrationData validUser(){
        return new UserRegistrationData(
                "Testtest",
                "Test@tests",
                "Mr",
                "Testtest123",
                "11",
                11,
                "2011",
                false,
                false,
                "Test",
                "test",
                "Test.co",
                "Testville",
                "India",
                "Tests",
                "NTC",
                "11111",
                "0123456789"
        );
    }
    public static  UserRegistrationData newUser(){
        return new UserRegistrationData(
                "Testtest",
                "Test@tests"+System.currentTimeMillis(),
                "Mr",
                "Testtest123",
                "11",
                11,
                "2011",
                false,
                false,
                "Test",
                "test",
                "Test.co",
                "Testville",
                "India",
                "Tests",
                "NTC",
                "11111",
                "0123456789"
        );
    }
}
