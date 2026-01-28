package extraUtilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigurationReader {

    public static String getProperty(String moduleName, String propertyKey) {

        Properties config = new Properties();
        String path = "src/test/resources/Properties/" + moduleName + ".properties";

        try {
            FileInputStream file = new FileInputStream(path);
            config.load(file);
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (config.containsKey(propertyKey)) {
            return config.getProperty(propertyKey);
        }

        return "Invalid property key!!";
    }
}