package common;

import com.codeborne.selenide.Configuration;


public class Config {
    /**
     * Spesify the browser for test
     * Chrome_Win
     * Mozilla_Win
     **/
    public static final String BROWSER = "chrome";
    /**
     * Clear browser cookies after each iteration
     **/
    public static final Boolean CLEAR_COOKIES = false;
    /**
     * To keep the browser open after all tests
     **/
    public static final Boolean BROWSER_OPEN = false;
    public static final Boolean CLEAR_REPORT_DIR = true;

    static {
        //Configuration.holdBrowserOpen = BROWSER_OPEN;
        Configuration.reportsFolder = "build/reports/tests";
        Configuration.browser = BROWSER;
    }
}
