package config;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import util.ErrorCodes;
import java.io.FileReader;

public class AppSettings {


    private static JSONObject config;


    static {
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader("src/config.json")) {
            config = (JSONObject) parser.parse(reader);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public static String getValue(String key) {
        if (config != null) {
            return (String) config.get(key);
        } else {
            throw new RuntimeException(ErrorCodes.CONFIG_LOAD_ERROR);
        }
    }


    public static JSONObject getPlatformSettings(String platform) {
        if (config != null) {
            return (JSONObject) config.get(platform);
        } else {
            throw new RuntimeException(ErrorCodes.CONFIG_LOAD_ERROR);
        }
    }
}
