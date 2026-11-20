
package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class PropertyReader {

    private static final Properties properties = new Properties();

    private static final String path =
            System.getProperty("user.dir")
                    + "/src/main/resources/Dataproperties";

    static {
        try (FileInputStream fileInputStream =
                     new FileInputStream(path)) {

            properties.load(fileInputStream);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Unable to load properties file from: " + path, e
            );
        }
    }

    public static String readkey(String key) {

        String value = properties.getProperty(key);

        if (value == null || value.trim().isEmpty()) {
            throw new RuntimeException("Missing or empty property: " + key);
        }

        return value.trim();
    }
}
