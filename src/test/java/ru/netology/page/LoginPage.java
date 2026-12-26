package ru.netology.page;


import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.Keys;
import ru.netology.data.DataHelper;

import static com.codeborne.selenide.Condition.exactText;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class LoginPage {
    private final SelenideElement loginField = $("[data-test-id=login] input");
    private final SelenideElement passwordField = $("[data-test-id=password] input");
    private final SelenideElement loginButton = $("[data-test-id=action-login]");
    private final SelenideElement errorNotification = $("[data-test-id=error-notification] .notification__content");
    private final SelenideElement errorCloseButton = $("[data-test-id=error-notification] button");

    public VerificationPage validLogin(DataHelper.AuthInfo info) {
        fillFormAndSubmit(info);
        return new VerificationPage();
    }

    public void invalidLogin(DataHelper.AuthInfo info) {
        fillFormAndSubmit(info);
    }

    private void fillFormAndSubmit(DataHelper.AuthInfo info) {
        loginField.sendKeys(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE);
        loginField.setValue(info.login());
        passwordField.sendKeys(Keys.chord(Keys.SHIFT, Keys.HOME), Keys.BACK_SPACE);
        passwordField.setValue(info.password());
        loginButton.click();
    }

    public void verifyErrorNotification(String expectedText) {
        errorNotification.shouldBe(visible).shouldHave(exactText(expectedText));
        errorCloseButton.click();
    }
}