package driver;

import config.AppSettings;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.AppiumDriver;
import org.json.simple.JSONObject;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URL;


public class AndroidDriverFactory implements DriverFactory {


    @Override
    public AppiumDriver createDriver() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        JSONObject androidSettings = AppSettings.getPlatformSettings("android");


        if (androidSettings != null) {
            for (Object key : androidSettings.keySet()) {
                capabilities.setCapability((String) key, androidSettings.get(key));
            }
        }

        try {
            // Retrieves Appium server URL from configuration and initializes AndroidDriver
            return new AndroidDriver(new URL(AppSettings.getValue("appiumUrl")), capabilities);
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
