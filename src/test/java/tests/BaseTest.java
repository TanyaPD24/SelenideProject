package tests;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import com.codeborne.selenide.logevents.SelenideLogger;
import constants.Constant;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;
import pages.LoginPage;
import pages.ProductPage;

import java.io.File;
import java.time.LocalTime;
import java.util.Objects;

import static common.Config.*;

@ExtendWith(Listener.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class BaseTest {
    protected BasePage basePage = new BasePage();
    protected LoginPage loginPage = new LoginPage();
    protected ProductPage productPage = new ProductPage();
    public static final Logger LOGGER = LoggerFactory.getLogger(BaseTest.class);

    static {
        LOGGER.info("Start time: {}", LocalTime.now());
        LOGGER.info("Start clear report dir: build/reports ...");

        // Clear allure-results directory
        File allureResults = new File("allure-results");
        if (allureResults.exists() && allureResults.isDirectory()) {
            File[] files = allureResults.listFiles();
            if (files != null) {
                for (File item : files) {
                    if (item.isFile()) {
                        item.delete();
                    }
                }
            }
        }

        // Clear reports directory if configured
        if (CLEAR_REPORT_DIR) {
            File reportsDir = new File("build/reports/tests");
            if (reportsDir.exists() && reportsDir.isDirectory()) {
                File[] files = reportsDir.listFiles();
                if (files != null) {
                    for (File item : files) {
                        if (item.isFile()) {
                            item.delete();
                        }
                    }
                }
            }
        }

        // Инициализация AllureSelenide
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
                        .includeSelenideSteps(true));
    }

    @BeforeEach
    public void setUp() {
        LOGGER.info("Opening URL: {}", Constant.URL);
        basePage.goToUrl(Constant.URL);
    }

    @AfterEach
    void clearCookiesAndLocalStorages() {
        if (CLEAR_COOKIES && WebDriverRunner.hasWebDriverStarted()) {
            try {
                Selenide.clearBrowserCookies();
                Selenide.clearBrowserLocalStorage();
                Selenide.executeJavaScript("window.sessionStorage.clear();");
                LOGGER.info("Browser cookies and storage cleared successfully");
            } catch (Exception e) {
                LOGGER.error("Failed to clear browser cookies/storage: {}", e.getMessage());
            }
        }
    }

    @AfterAll
    static void closeBrowser() {
        if (!BROWSER_OPEN && WebDriverRunner.hasWebDriverStarted()) {
            Selenide.closeWebDriver();
            LOGGER.info("Browser closed after all tests");
        } else if (BROWSER_OPEN) {
            LOGGER.info("Browser left open for debugging (BROWSER_OPEN = true)");
        }
    }
}