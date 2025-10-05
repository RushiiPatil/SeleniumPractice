package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamicelement {
    public static void main(String[] args) throws InterruptedException {
        WebDriver Driver=new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
        Driver.findElement(By.xpath("//a[@value='MAA']")).click();
        Thread.sleep(2000);
        Driver.findElement(By.xpath("(//a[@value='BLR'])[2]")).click();
    }
}
