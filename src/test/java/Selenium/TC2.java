package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.*;
import java.time.Duration;

public class TC2 {
@Test
    public void test()
{
    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.navigate().to("http://practice.automationtesting.in");
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.findElement(By.id("menu-item-40")).click();
    driver.findElement(By.xpath("//a[contains(@title,'Automation Practice Site')]")).click();
    List<WebElement> newArrivals= driver.findElements(By.xpath("//div[contains(@class,'themify_builder_sub_row clearfix gutter-default   sub_row_1-0-2')]/div"));
    Assert.assertEquals(newArrivals.size(),3);
    newArrivals.get(0).click();
   String bookName= driver.findElement(By.xpath("//h1[contains(@class,'product_title entry-title')]")).getText();
   Assert.assertEquals(bookName,"Selenium Ruby");
   driver.findElement(By.xpath("//button[contains(@class,'single_add_to_cart_button')]")).click();
   driver.quit();
}
}
