package com.awesomeqa.data;

import java.util.concurrent.ThreadLocalRandom;

public final class TestData {

    public static final String PASSWORD = "Test@1234";

    private TestData() {
    }

    public static class User {

        private final String firstName;
        private final String lastName;
        private final String email;
        private final String telephone;
        private final String password;

        public User(String firstName, String lastName, String email, String telephone, String password) {
            this.firstName = firstName;
            this.lastName = lastName;
            this.email = email;
            this.telephone = telephone;
            this.password = password;
        }

        public String getFirstName() {
            return firstName;
        }

        public String getLastName() {
            return lastName;
        }

        public String getEmail() {
            return email;
        }

        public String getTelephone() {
            return telephone;
        }

        public String getPassword() {
            return password;
        }
    }

    public static User newUser() {
        int random = ThreadLocalRandom.current().nextInt(1000, 9999);
        String email = "qa" + System.currentTimeMillis() + random + "@example.com";
        return new User("QA", "Tester" + random, email, "0501234567", PASSWORD);
    }

    public static String uniqueEmail() {
        return "qa" + System.currentTimeMillis() + ThreadLocalRandom.current().nextInt(1000, 9999) + "@example.com";
    }
}
