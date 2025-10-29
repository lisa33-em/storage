package com.MWS.storage.sql;

public class Main {
    public static void main(String[] args) {
        User newUser = new User(2122, "Лиза", "eeeem@gmail.com", "+8 (910) 979-75-55","hjrgfiuyreiuyr");
        System.out.println(newUser.toString());
        ValidationResult errors = Validator.validate(newUser);
        if (errors.isValid() && errors.getErrors().isEmpty()) {
            System.out.println("Data is correct");
        } else {
            System.out.println("Data is NOT valid");
            for(String error: errors.getErrors()) {
                System.out.println(error);
            }
        }
    }
}
