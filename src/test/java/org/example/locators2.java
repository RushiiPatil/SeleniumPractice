package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

import java.time.Duration;

public class locators2 {
    public static void main(String[]args) throws InterruptedException {
        WebDriver Driver=new ChromeDriver();
        Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1));
        String password1=password(Driver);
        Driver.get("https://rahulshettyacademy.com/locatorspractice/");
        Driver.findElement(By.id("inputUsername")).sendKeys("Rushipatil82087@Gmailcom");
        Driver.findElement(By.name("inputPassword")).sendKeys(password1);
        Driver.findElement(By.className("signInBtn")).click();
        Thread.sleep(2000);
        Driver.findElement(By.tagName("p")).getText();
        Assert.assertEquals( Driver.findElement(By.tagName("p")).getText(),"You are successfully logged in.");
        Driver.findElement(By.xpath("//button[text()='Log Out']")).click();
        
    }
    public static String password( WebDriver Driver) throws InterruptedException {
        Driver.get("https://rahulshettyacademy.com/locatorspractice/");
        Driver.findElement(By.linkText("Forgot your password?")).click();
        Thread.sleep(2000);
        Driver.findElement(By.className("reset-pwd-btn")).click();
       String pass=Driver.findElement(By.className("infoMsg")).getText();
      String[] passarray=pass.split("'");
     String password1= passarray[1].split("'")[0];
     return password1;


    }
}
