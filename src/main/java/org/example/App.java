package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class App {
    static WebDriver driver;
    public static void main(String[] args) throws FileNotFoundException , IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir")+"//src//main//resources//config.properties");
        prop.load(fis);

        String browserName = prop.getProperty("browser");
        String appUrl = prop.getProperty("url");

        if(browserName.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        else if(browserName.equalsIgnoreCase("firefox")) {
            driver = new FirefoxDriver();
        }
        driver.get(appUrl);
        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Wait until search box is visible
        WebElement searchbox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        searchbox.clear();
        searchbox.sendKeys("mobile smartphones under 30000");

        WebElement search = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("nav-search-submit-button")));
        search.click();
        WebElement tex = driver.findElement(By.xpath("//span[contains(text() ,'results')]"));
        System.out.println("Total results available: " + tex.getText());
        String tobechecked = "mobile smartphones under 30000";
        String webval = driver.findElement(By.id("twotabsearchtextbox")).getAttribute("value");
        if(webval.equals(tobechecked))
        {
            System.out.println("Search string matches");
        }
        else {
            System.out.println("Search string not matches");
        }

        WebDriverWait wa = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wa.until(ExpectedConditions.visibilityOfElementLocated(By.id("a-autoid-0-announce")));
         element.click();
        driver.quit();

    }
}
