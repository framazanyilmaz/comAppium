package driver;

import config.AppSettings;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;
import org.json.simple.JSONObject;
import org.openqa.selenium.remote.DesiredCapabilities;
import java.net.MalformedURLException;
import java.net.URL;
import static util.ErrorCodes.*;


public class IOSDriverFactory implements DriverFactory {

    @Override
    public AppiumDriver createDriver() {
        DesiredCapabilities capabilities = new DesiredCapabilities();
        JSONObject iosSettings = AppSettings.getPlatformSettings("ios");

        if (iosSettings != null) {
            for (Object key : iosSettings.keySet()) {
                capabilities.setCapability((String) key, iosSettings.get(key));
            }
        }

        try {
            return new IOSDriver(new URL(AppSettings.getValue("appiumUrl")), capabilities);
        } catch (MalformedURLException e) {
            throw new RuntimeException(INVALID_APPIUM_URL_ERROR, e);
        }
    }
}
