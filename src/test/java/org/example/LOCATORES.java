package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class LOCATORES {
    public static void main(String[]args) throws InterruptedException {
        WebDriver Driver=new ChromeDriver();
        Driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3));
        Driver.get("https://rahulshettyacademy.com/locatorspractice/");
        Driver.findElement(By.id("inputUsername")).sendKeys("Rushipatil82087@Gmailcom");
        Driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacadem");
        Driver.findElement(By.className("signInBtn")).click();
        System.out.println(Driver.findElement(By.cssSelector("p.error")).getText());
        Driver.findElement(By.linkText("Forgot your password?")).click();
        Driver.findElement(By.xpath("//input[@placeholder=\"Name\"]")).sendKeys("Rushi");
        Driver.findElement(By.xpath("//input[@placeholder=\"Email\"]")).sendKeys("RushiPatil82087@gmail.com");
        Driver.findElement(By.xpath("//input[@placeholder=\"Phone Number\"]")).sendKeys("9890912747");
        Driver.findElement(By.className("reset-pwd-btn")).click();
        System.out.println(Driver.findElement(By.className("infoMsg")).getText());
        Driver.findElement(By.className("go-to-login-btn")).click();

        Driver.findElement(By.id("inputUsername")).sendKeys("Rushipatil82087@Gmailcom");
        Driver.findElement(By.name("inputPassword")).sendKeys("rahulshettyacademy");

        Driver.findElement(By.className("signInBtn")).click();




    }
}
