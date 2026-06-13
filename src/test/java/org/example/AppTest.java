package org.example;
import java.util.*;

import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import util.ExcelUtil;

import java.time.Duration;


public class AppTest {
    WebDriver driver;
    WebDriverWait wait;
    String searchText;

    @Parameters("browser")
    @BeforeClass
    public void setUp(String browser) {
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        } else if (browser.equalsIgnoreCase("edge")) {
            driver = new EdgeDriver();
        } else {
            throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void scrollToEnd(WebDriver driver,int maxScrolls) {
        Actions actions = new Actions(driver);

        for (int i = 0; i < maxScrolls; i++) {
            actions.sendKeys(Keys.PAGE_DOWN)   // scroll one page
                    .pause(Duration.ofMillis(400)) // pause visibly
                    .perform();

            long newHeight = ((Number)((JavascriptExecutor) driver)
                    .executeScript("return window.pageYOffset + window.innerHeight")).longValue();
            long totalHeight = ((Number)((JavascriptExecutor) driver)
                    .executeScript("return document.body.scrollHeight")).longValue();

            if (newHeight >= totalHeight) break;
        }
    }


    @Test(priority = 1)
    public void openAmazon() throws InterruptedException{
        driver.get("https://www.amazon.in/");

        // Read search text from Excel (Sheet1, row 0, col 0)
          searchText = ExcelUtil.getCellValue(
                "C://Users//2487768//Downloads//data.xlsx/",
                "Sheet1",
                1,
                0
        );

        WebElement searchbox = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("twotabsearchtextbox")));
        searchbox.clear();
        searchbox.sendKeys(searchText);

        WebElement searchicon = wait.until(
                ExpectedConditions.elementToBeClickable(By.id("nav-search-submit-button")));
        searchicon.click();

        // Scroll down in increments of 300 pixels

        scrollToEnd( driver, 50);

        WebElement tex1 = driver.findElement(By.xpath("//span[contains(text(),'results')]"));

        WebElement tex2 = driver.findElement(By.className("a-color-state"));
        System.out.println("Total Search results: " + tex1.getText()+" "+ tex2.getText());
    }

    @Test(priority = 2)
            void verifySearchResult()
    {
        String webval = driver.findElement(By.id("twotabsearchtextbox")).getAttribute("value");

        if (webval.equals(searchText)) {
            System.out.println("Search string matches");
        } else {
            System.out.println("Search string not matches");
        }
    }

    @Test(priority = 3)
    void selectDropdown()
    {
        WebElement dropdownele = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='a-autoid-0']/span")));
        dropdownele.click();

        List<WebElement> choice = driver.findElements(By.xpath("//div[@class='a-popover-wrapper']//li"));
        System.out.println("Choices in the dropdown are listed:");
        for(WebElement ele : choice)
        {
            System.out.println(ele.getText());
        }
        System.out.println("The total no of choices in the dropdown is "+choice.size());
    }

    @Test(priority = 4)
    void clickNewestArrival () throws InterruptedException
    {
        WebElement newele = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//a[text() = 'Newest Arrivals']")));
        newele.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.s-main-slot")));

        scrollToEnd( driver, 50);
       WebElement prin = driver.findElement(By.xpath("//span[@class = 'a-dropdown-prompt']"));
        System.out.println("It selected "+ prin.getText()+" from the dropdown options.");

    }

   @AfterClass
    public void tearDown() {
        if (driver != null) {
                driver.quit();
            }
        }
}
