package pages;

import com.codeborne.selenide.SelenideElement;

import com.codeborne.selenide.Condition;
import static com.codeborne.selenide.Selenide.*;

import static com.codeborne.selenide.WebDriverRunner.url;
import static constants.Constant.CART_PAGE_URL;
import static constants.Constant.EXPECTED_NAME_FIRST_PRODUCT;


public class ProductPage extends BasePage{

    private final SelenideElement selectProduct1 = $x("//button[@id='add-to-cart-sauce-labs-backpack']");

//    @FindBy(id = "add-to-cart-sauce-labs-bike-light")
//    private WebElement selectProduct2;
//
//    @FindBy(id= "add-to-cart-sauce-labs-backpack")
//    private WebElement selectProduct3;

    private final SelenideElement cart = $x("shopping_cart_link");
    private final SelenideElement removeButtonFirstProduct = $("#remove-sauce-labs-backpack");
    private final SelenideElement price1FirstProduct = $("#shopping_cart_container");
    private final SelenideElement cartProductName = $(".cart_item .inventory_item_name");

    public void selectFirstProduct() {
        selectProduct1.shouldBe(Condition.visible).click();
        System.out.println("Первый товар добавлен в корзину");
    }

    public void clickCart() {
        //cart.click();
        open(CART_PAGE_URL);
        System.out.println("Перешли в корзину. URL: " + url());
    }

    public void removeFirstProduct() {
        removeButtonFirstProduct.shouldBe(Condition.visible).click();
        System.out.println("Первый товар удален из корзины");
    }

    public void assertAddFirstProduct() {
        cartProductName.shouldBe(Condition.visible)
                .shouldHave(Condition.text(EXPECTED_NAME_FIRST_PRODUCT));
        String actualNameFirstProduct = cartProductName.getText();
        System.out.println("Прверка названия первого товара: " + actualNameFirstProduct);
    }

    public void assertRemoveFirstProduct() {
        removeButtonFirstProduct.shouldBe(Condition.disappear);
        System.out.println("Первый товар удален из корзины");
    }
}
