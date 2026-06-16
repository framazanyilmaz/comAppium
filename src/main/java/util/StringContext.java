package util;

import java.util.HashMap;
import java.util.Map;


public class StringContext {


    private static final Map<String, String> dataMap = new HashMap<>();


    public static void setData(String key, String value) {
        dataMap.put(key, value);
    }


    public static String getData(String key) {
        return dataMap.get(key);
    }

    public static void clearAllData() {
        dataMap.clear();
    }
}
