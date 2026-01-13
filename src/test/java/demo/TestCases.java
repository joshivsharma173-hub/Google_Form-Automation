package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;

public class TestCases {
    ChromeDriver driver;

    /*
     * TODO: Write your tests here with testng @Test annotation.
     * Follow `testCase01` `testCase02`... format or what is provided in
     * instructions
     */

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */

    @Test
    public void testCase01() throws InterruptedException {
        System.out.println("Testcase starts");
        Wrappers wrapper = new Wrappers(driver);
        wrapper.navigateToUrl(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        By nameLocator1 = By.xpath("//div[@class='rFrNMe k3kHxc RdH0ib yqQS1 zKHdkd']//input[@type='text']");

        // WebElement name = driver.findElement(By.xpath("//div[@class='rFrNMe k3kHxc
        // RdH0ib yqQS1 zKHdkd']//input[@type='text']"));
        wrapper.enterText(nameLocator1, "Crio Learner");
        System.out.println("Waiting for 3 mins.....");

        Thread.sleep(3000);
        long epoch = System.currentTimeMillis() / 1000;
        By quesLocator = By.xpath("//textarea[@aria-label='Your answer']");
        wrapper.enterText(quesLocator, "I want to be the best QA Engineer! " + epoch + "''");
        System.out.println("Waiting for 3 mins.....");

        Thread.sleep(3000);
          System.out.println("Waiting for 3 mins.....");
      
        wrapper.radioButton("0 - 2");
        Thread.sleep(3000);

        wrapper.checkBox("java");
        wrapper.checkBox("selenium");
        wrapper.checkBox("testng");
          System.out.println("Waiting for 3 mins.....");
      
        Thread.sleep(3000);

        By dropdownLocator = By.xpath("//div[@role='listbox']//span[contains(text(),'Choose')]");
        WebElement dropdwnEle = driver.findElement(dropdownLocator);
        wrapper.scroll(driver.findElement(dropdownLocator));
        wrapper.clickButtons(dropdwnEle);
          System.out.println("Waiting for 3 mins.....");
      
        Thread.sleep(3000);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            List<WebElement> options = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                    By.xpath("//div[contains(@class,'ncFHed')]//div[contains(@class,'OIC')]")));
            wrapper.dropdownOptions(options, "Mr");

        } catch (Exception e) {
            System.out.println("failed");
        }
          System.out.println("Waiting for 3 mins.....");
      
        Thread.sleep(3000);

        By dateLocator = By.xpath("//input[@type='date']");
        String date = wrapper.getDateNdaysAgo(7);
        System.out.println("Date is ====>" + date);
        wrapper.enterText(dateLocator, date);
        System.out.println("Waiting for 3 mins.....");
        Thread.sleep(3000);

        By hourLocator = (By.xpath("//input[@aria-label='Hour']"));
        By minLocator = By.xpath("//input[@aria-label='Minute']");
        wrapper.enterText(hourLocator, "07");
        wrapper.enterText(minLocator, "30");
        System.out.println("Waiting for 3 mins.....");

        Thread.sleep(5000);

        By submitLocator = By.xpath("//span[text()='Submit']");
        wrapper.clickButtons(driver.findElement(submitLocator));
        System.out.println("Waiting for 3 min.....");
        WebElement mess=driver.findElement(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']"));

        System.out.println("Success Message is ========>" + mess.getText());

    }

    @BeforeTest
    public void startBrowser() {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log");

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest() {
        // driver.close();
        driver.quit();

    }
}