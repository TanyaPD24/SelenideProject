package tests;

import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Attachment;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Listener implements TestWatcher {
    private static final Logger LOGGER = LoggerFactory.getLogger(Listener.class);

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        String testName = context.getTestMethod().get().getName();
        LOGGER.info("Test {} = FAILED!", testName);
        LOGGER.info("Error: {}", cause.getMessage());

        // Прикрепляем скриншот к Allure
        takeScreenshot();
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    public byte[] takeScreenshot() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            try {
                return ((TakesScreenshot) WebDriverRunner.getWebDriver())
                        .getScreenshotAs(OutputType.BYTES);
            } catch (Exception e) {
                LOGGER.error("Failed to take screenshot: {}", e.getMessage());
            }
        }
        return new byte[0];
    }
}