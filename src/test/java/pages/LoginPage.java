package pages;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Assertions;

import static com.codeborne.selenide.Selenide.*;
import static constants.Constant.*;


public class LoginPage extends BasePage {

    private final SelenideElement userName = $x("//input[@id='user-name']");
    private final SelenideElement userPassword = $x("//input[@id='password']");
    private final SelenideElement buttonLogin = $x("//input[@id='login-button']");
    private final SelenideElement errorMessage = $x("[data-test='error']");
    private final SelenideElement actualNameProductPage = $x("//span[@class='title']");

    public void assertTitle() {
        String actualTitle = title();

        assert actualTitle != null;
//        if (actualTitle.equals(EXPECTED_TITLE)) {
//            System.out.println("Actual title - OK - " + EXPECTED_TITLE);
//        } else {
//            System.out.println("not ok - " + actualTitle);
//        }
        Assertions.assertEquals(EXPECTED_TITLE, actualTitle);

    }

    public void urlTitle () {
        String baseTitle = title();
        System.out.println("Expected title - " + baseTitle);
    }

    public void login(String username, String password) {
       userName.shouldBe(Condition.visible);
        if (username != null) {
            userName.setValue(username);
        }
        if (password != null) {
            userPassword.setValue(password);
        }
        buttonLogin.shouldBe(Condition.visible).click();
    }

    public void assertNameProductPage() {
        actualNameProductPage.shouldBe(Condition.visible)
                .shouldHave(Condition.text(EXPECTED_TITLE_PRODUCT_PAGE));
    }

    public void assertErrorMessageForPassword() {
        errorMessage.shouldBe(Condition.visible)
                .shouldHave(Condition.text("Epic sadface: Password is required"));
    }

    public void closeErrorMessage() {
        errorMessage.shouldBe(Condition.visible);
        SelenideElement closeButton = $(".error-button");
        closeButton.click();
    }

    public void assertErrorMessageForCredentials() {
        errorMessage.shouldBe(Condition.visible)
                .shouldHave(Condition.text(ERROR_INVALID_CREDENTIALS));
        String actualError = errorMessage.getText();
        System.out.println("Проверка с неверными данными: " + actualError);
    }
}
