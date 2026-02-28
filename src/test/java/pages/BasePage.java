package pages;

import static com.codeborne.selenide.Selenide.*;

public class BasePage {
    /**
     *
     * The method for navigating to a URL
     */
    public void goToUrl(String url) {
      open(url);
    }
}
