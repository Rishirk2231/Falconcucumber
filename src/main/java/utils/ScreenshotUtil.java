package utils;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import base.baseClass;

public class ScreenshotUtil extends baseClass {

    public static String captureScreenshot(String testName)
            throws IOException {

        String timeStamp =
                new SimpleDateFormat("yyyyMMddHHmmss")
                .format(new Date());

        File src =
                ((TakesScreenshot) driver)
                .getScreenshotAs(OutputType.FILE);

        String path =
                "screenshots/" + testName +
                "_" + timeStamp + ".png";

        File dest = new File(path);

        FileUtils.copyFile(src, dest);

        return path;
    }
}