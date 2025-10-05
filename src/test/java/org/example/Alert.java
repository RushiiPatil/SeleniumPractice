package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert {
    public static void main(String[] args) {
        WebDriver Driver=new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        Driver.findElement(By.id("name")).sendKeys("pankaj");
        Driver.findElement(By.id("alertbtn")).click();
        System.out.println(Driver.switchTo().alert().getText());
        Driver.switchTo().alert().accept();
    }
}
