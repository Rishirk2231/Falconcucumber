package utils;

import java.io.File;
import java.io.FileReader;
import java.util.Properties;

public class ConfigReader {

    public static Properties prop;

    public ConfigReader() {

        try {

            File f = new File(
                    System.getProperty("user.dir")
                    + "\\src\\test\\resources\\Configfiles\\config.properties"
            );

            FileReader fr = new FileReader(f);

            prop = new Properties();

            prop.load(fr);

        }

        catch(Exception e) {

            e.printStackTrace();
        }
    }

    public String getBrowser() {

        return prop.getProperty("browser");
    }

    public String getUrl() {

        return prop.getProperty("testurl");
    }

    public String getUsername() {

        return prop.getProperty("username");
    }

    public String getPassword() {

        return prop.getProperty("password");
    }
}