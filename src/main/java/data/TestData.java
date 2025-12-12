package data;

import com.github.javafaker.Faker;

public class TestData {
    public static final String BASE_URL = "https://stellarburgers.education-services.ru/";
    public static final String BASE_URI = BASE_URL;

    private static final Faker FAKER = new Faker();

    public static final String EMAIL =
            FAKER.name().lastName().toLowerCase() + FAKER.regexify("[0-9]{4}") +"@yandex.ru";

    public static final String PASSWORD = FAKER.regexify("[0-9]{6}");

    public static final String NAME = FAKER.name().firstName();
}
