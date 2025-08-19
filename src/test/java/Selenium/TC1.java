package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

public class TC1 {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("http://practice.automationtesting.in");
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.findElement(By.xpath("//li[@id='menu-item-40']/a")).click();
        driver.findElement(By.xpath("//div[@id='site-logo']/a")).click();
        List<WebElement> totalProduct=driver.findElements(By.linkText("Add to basket"));
        if(totalProduct.size()==3)
        {
            System.out.println("page has three arrivals");
        }
        else
        {

            System.out.println("Page Has More than or less than three arival");
        }





    }
}
