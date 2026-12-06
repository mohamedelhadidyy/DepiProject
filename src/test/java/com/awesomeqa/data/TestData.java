package com.awesomeqa.data;

import java.util.concurrent.ThreadLocalRandom;

public final class TestData {

    public static final String PASSWORD = "Test@1234";

    private TestData() {
    }

    public record User(String firstName, String lastName, String email, String telephone, String password) {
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
