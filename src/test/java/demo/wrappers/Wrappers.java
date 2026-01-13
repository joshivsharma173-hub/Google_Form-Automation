package demo.wrappers;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class Wrappers {

    ChromeDriver driver;
    WebDriverWait wait;

    public Wrappers(ChromeDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void navigateToUrl(String url) {

        this.driver.get(url);
        wait.until(ExpectedConditions.urlContains("viewform"));

    }

    public void enterText(By loc, String input) {
        WebElement ele = wait.until(ExpectedConditions.elementToBeClickable(loc));
        ele.sendKeys(input);
    }

    public void clickButtons(WebElement ele){
        JavascriptExecutor js =(JavascriptExecutor) driver;
        js.executeScript("arguments[0].click()", ele);
    }
    //div[contains(@class,'ncFHed')]//div[contains(@class,'OIC')]
    public void checkBox(String text){
        List<WebElement> list = driver.findElements(By.className("eBFwI"));
        for(WebElement ele :list){
            if(ele.getText().toLowerCase().equals(text)){
                ele.click();
                break;
            }
        }

    }

    public void radioButton(String text){
        List<WebElement> list = driver.findElements(By.className("nWQGrd"));
        System.out.println(list.size());
        for(WebElement ele :list){
            if(ele.getText().equals(text)){
                ele.click();
                break;
            }
        }

    }

    public void dropdownOptions(List<WebElement> list ,String text){
       
        for(WebElement webelement :list ){
            if(webelement.getText().equals(text)){
                webelement.click();
                break;
            }
        }


    }

    public String getDateNdaysAgo(int days){
        LocalDate currenDate = LocalDate.now();

        LocalDate dateMinus7Days = currenDate.minusDays(days);

        DateTimeFormatter formater = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        String formattedDate = dateMinus7Days.format(formater);

        return formattedDate;
    }




    public void scroll(WebElement ele){
        JavascriptExecutor js =(JavascriptExecutor) driver;
        
        //js.executeScript("window.scrollBy(0,1700)", "");
        js.executeScript("arguments[0].scrollIntoView()",ele);
    }

}
