package base;

import config.AppSettings;
import driver.DriverManager;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.json.simple.JSONObject;


public class BaseTest {

    public static AppiumDriver driver;


    private static final String PLATFORM = "android";
    private static final JSONObject platformSettings = AppSettings.getPlatformSettings(PLATFORM);
    private static final String APP_PACKAGE = (String) platformSettings.get("appPackage");
    private static final String APP_PATH = (String) platformSettings.get("app");


    public static void initializeDriver() {
        if (driver == null) {
            driver = (AppiumDriver) DriverManager.getDriver();
        }
    }


    public static void reinstallApp() {
        if (driver == null) {
            initializeDriver();
        }


        if (driver instanceof AndroidDriver) {
            reinstallAppOnAndroid((AndroidDriver) driver);
        } else if (driver instanceof IOSDriver) {
            reinstallAppOnIOS((IOSDriver) driver);
        }
    }


    private static void reinstallAppOnAndroid(AndroidDriver androidDriver) {
        if (androidDriver.isAppInstalled(APP_PACKAGE)) {
            androidDriver.removeApp(APP_PACKAGE);
        }
        androidDriver.installApp(APP_PATH);
        androidDriver.activateApp(APP_PACKAGE);
    }


    private static void reinstallAppOnIOS(IOSDriver iosDriver) {
        if (iosDriver.isAppInstalled(APP_PACKAGE)) {
            iosDriver.removeApp(APP_PACKAGE);
        }
        iosDriver.installApp(APP_PATH);
        iosDriver.activateApp(APP_PACKAGE);
    }


    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}
