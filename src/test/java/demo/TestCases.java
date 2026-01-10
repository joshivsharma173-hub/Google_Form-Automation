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
    @Test
    public void testCase01() throws InterruptedException {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("Hello World");
        driver.get(
                "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");
        WebElement name = driver
                .findElement(By.xpath("//div[@class='rFrNMe k3kHxc RdH0ib yqQS1 zKHdkd']//input[@type='text']"));
        name.sendKeys("Crio Learner");
        WebElement ques1 = driver.findElement(By.xpath("//textarea[@aria-label='Your answer']"));
        ques1.sendKeys("I want to be the best QA Engineer! 1710572021");
        driver.findElement(By.xpath("//span[text()='0 - 2']")).click();
        WebElement java = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Java']")));
        WebElement selenium = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Selenium']")));
        WebElement springboot = driver.findElement(By.xpath("//div[@id='i40']"));
        WebElement testng = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='TestNG']")));
        java.click();
        selenium.click();
        testng.click();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1700)", "");

        // WebElement dropbox = driver.findElement(By.xpath("//div[@role='listbox']"));
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='listbox']")));
        dropdown.click();

        //WebElement Mr = driver.findElement(By.xpath("//div[@role='option']//span[text()='Mr']"));
        WebElement mrOption = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='option']//span[text()='Mr']")));
        mrOption.click();

        WebElement date = driver.findElement(By.xpath("//input[@type='date']"));
        date.sendKeys("03012026");

        WebElement timeHrs = driver.findElement(By.xpath("//input[@aria-label='Hour']"));
        timeHrs.sendKeys("07");

        WebElement timeMin = driver.findElement(By.xpath("//input[@aria-label='Minute']"));
        timeMin.sendKeys("30");

        driver.findElement(By.xpath("//span[text()='Submit']")).click();

        Boolean status = wait.until(ExpectedConditions.urlContains("formResponse"));
        WebElement succesMess = driver.findElement(By.xpath("//div[text()='Thanks for your response, Automation Wizard!']"));
        String mess = succesMess.getText();
        System.out.println(mess + "==> " + status);
        System.out.println("Google registration successfull");
        System.out.println("Closing browser");
    }

    /*
     * Do not change the provided methods unless necessary, they will help in
     * automation and assessment
     */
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