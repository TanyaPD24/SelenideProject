package tests;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.WebDriverRunner;
import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.nio.file.Files;

public class Listener implements TestWatcher {
    private static final Logger LOGGER = LoggerFactory.getLogger(Listener.class);

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        String testName = context.getTestMethod().get().getName();
        LOGGER.info("=========================================");
        LOGGER.info("Test {} = FAILED!", testName);
        LOGGER.info("Error: {}", cause.getMessage());
        LOGGER.info("=========================================");

        // 1. Сохраняем через Selenide (в файл)
        String screenshotPath = Selenide.screenshot(testName + "_failure");
        LOGGER.info("Screenshot saved to file: {}", screenshotPath);

        // 2. Прикрепляем файл напрямую к Allure
        try {
            File screenshotFile = new File(screenshotPath);
            if (screenshotFile.exists()) {
                Allure.addAttachment(testName + "_screenshot_file", "image/png",
                        Files.newInputStream(screenshotFile.toPath()).toString());
                LOGGER.info("Screenshot file attached to Allure: {} bytes", screenshotFile.length());
            }
        } catch (Exception e) {
            LOGGER.error("Failed to attach screenshot file: {}", e.getMessage());
        }

        // 3. Прикрепляем через byte array
        byte[] screenshotBytes = takeScreenshot();
        if (screenshotBytes.length > 0) {
            LOGGER.info("Screenshot bytes attached: {} bytes", screenshotBytes.length);
        }

        // 4. Прикрепляем page source
        byte[] pageSource = getPageSource();
        if (pageSource.length > 0) {
            LOGGER.info("Page source attached: {} bytes", pageSource.length);
        }
    }

    @Attachment(value = "Screenshot bytes", type = "image/png")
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

    @Attachment(value = "Page source", type = "text/html")
    public byte[] getPageSource() {
        if (WebDriverRunner.hasWebDriverStarted()) {
            return WebDriverRunner.getWebDriver().getPageSource().getBytes();
        }
        return new byte[0];
    }
}