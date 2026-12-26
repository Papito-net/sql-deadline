package ru.netology.test;

import org.junit.jupiter.api.*;
import ru.netology.data.DataHelper;
import ru.netology.data.SQLHelper;
import ru.netology.page.LoginPage;

import static com.codeborne.selenide.Selenide.open;
import static ru.netology.data.SQLHelper.cleanAuthCodes;
import static ru.netology.data.SQLHelper.cleanDatabase;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)

public class BankLoginTest {
    LoginPage loginPage;

    @AfterAll
    static void tearDownAll() {
        cleanDatabase();
    }

    @BeforeEach
    void setUp() {
        loginPage = open("http://localhost:9999", LoginPage.class);
    }

    @AfterEach
    void tearDown() {
        cleanAuthCodes();
    }

    @Order(1)
    @Test
    @DisplayName("Should successfully login to dashboard with exist login and password from sut test data")
    void shouldSuccessfulLogin() {
        var authInfo = DataHelper.getAuthInfo();
        var verificationPage = loginPage.validLogin(authInfo);
        var verificationCode = SQLHelper.getVerificationCode();
        verificationPage.validVerify(verificationCode);
    }

    @Order(2)
    @Test
    @DisplayName("Should get error notification if user is not exist in base")
    void shouldGetErrorNotificationIfLoginWithRandomUserWithoutAddingToBase() {
        var authInfo = DataHelper.getRandomAuthInfo();
        loginPage.invalidLogin(authInfo);
        loginPage.verifyErrorNotification("Ошибка! Неверно указан логин или пароль");
    }

    @Order(3)
    @Test
    @DisplayName("Should block user after three invalid passwords")
    void shouldBlockUserAfterThreeInvalidPasswords() {
        var invalidAuthInfo = DataHelper.getInvalidPasswordAuthInfo();

        // 1-я попытка с неверным паролем
        loginPage.invalidLogin(invalidAuthInfo);
        loginPage.verifyErrorNotification("Ошибка! Неверно указан логин или пароль");

        // 2-я попытка с неверным паролем (обновляем страницу перед вводом)
        loginPage = open("http://localhost:9999", LoginPage.class);
        loginPage.invalidLogin(invalidAuthInfo);
        loginPage.verifyErrorNotification("Ошибка! Неверно указан логин или пароль");

        // 3-я попытка с неверным паролем (обновляем страницу перед вводом)
        loginPage = open("http://localhost:9999", LoginPage.class);
        loginPage.invalidLogin(invalidAuthInfo);
        loginPage.verifyErrorNotification("Ошибка! Неверно указан логин или пароль");

        // Проверяем в базе данных статус пользователя
        var status = SQLHelper.getUserStatus(invalidAuthInfo.login());
        Assertions.assertEquals("blocked", status);
    }

}