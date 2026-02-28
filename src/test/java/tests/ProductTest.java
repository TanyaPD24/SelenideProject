package tests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.title;
import static com.codeborne.selenide.WebDriverRunner.url;

public class ProductTest extends BaseTest {
    @BeforeEach
    public void setUpProductPage() {
        loginPage.login("standard_user", "secret_sauce");
        loginPage.assertNameProductPage();
        System.out.println("Current URL: " + url());
        System.out.println("Page title: " + title());
    }

    @Test
    public void selectFirstProductInProductPage() {
        productPage.selectFirstProduct();
        productPage.clickCart();
        productPage.assertAddFirstProduct();
        productPage.removeFirstProduct();
        productPage.assertRemoveFirstProduct();
    }
}
