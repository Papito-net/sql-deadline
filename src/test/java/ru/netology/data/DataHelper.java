package ru.netology.data;

import com.github.javafaker.Faker;

import java.util.Locale;


public class DataHelper {
    private static final Faker FAKER = new Faker(new Locale("en"));

    private DataHelper() {
    }

    public static AuthInfo getAuthInfo() {
        return new AuthInfo("vasya", "qwerty123");
    }

    public static AuthInfo getInvalidPasswordAuthInfo() {
        return new AuthInfo(getAuthInfo().login(), FAKER.internet().password());
    }

    public static AuthInfo getRandomAuthInfo() {
        return new AuthInfo(FAKER.name().username(), FAKER.internet().password());
    }

    public record AuthInfo(String login, String password) {
    }

    public record VerificationCode(String code) {
    }
}