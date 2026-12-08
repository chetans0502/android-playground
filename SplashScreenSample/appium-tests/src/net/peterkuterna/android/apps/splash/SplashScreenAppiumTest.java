package net.peterkuterna.android.apps.splash;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URL;

@Test
public class SplashScreenAppiumTest {

    private AndroidDriver driver;

    @BeforeClass
    public void startApp() throws MalformedURLException {
        UiAutomator2Options options = new UiAutomator2Options();
        options.setPlatformName("Android");
        options.setAutomationName("UiAutomator2");
        options.setAppPackage("net.peterkuterna.android.apps.splash");
        options.setAppActivity("net.peterkuterna.android.apps.splash.SplashScreenActivity");

        String serverUrl = System.getProperty("appium.server.url", "http://127.0.0.1:4723");
        driver = new AndroidDriver(new URL(serverUrl), options);
    }

    @Test
    public void displaysTheOfflineSplashMessage() {
        WebElement message = driver.findElement(
                By.id("net.peterkuterna.android.apps.splash:id/splash_message"));

        Assert.assertTrue(message.isDisplayed());
        Assert.assertEquals(message.getText(), "Welcome");
    }

    @AfterClass(alwaysRun = true)
    public void stopApp() {
        if (driver != null) {
            driver.quit();
        }
    }
}
