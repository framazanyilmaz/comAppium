package driver;

import config.AppSettings;
import io.appium.java_client.AppiumDriver;
import static util.ErrorCodes.*;


public class DriverManager {

    private static final String PLATFORM_KEY = "platform";

    public static AppiumDriver getDriver() {
        String platform = AppSettings.getValue(PLATFORM_KEY).toLowerCase();

        DriverFactory factory = selectDriverFactory(platform);
        return factory.createDriver();
    }


    private static DriverFactory selectDriverFactory(String platform) {
        switch (platform) {
            case "android":
                return new AndroidDriverFactory();
            case "ios":
                return new IOSDriverFactory();
            default:
                throw new IllegalArgumentException(UNSUPPORTED_PLATFORM_ERROR + platform);
        }
    }
}
