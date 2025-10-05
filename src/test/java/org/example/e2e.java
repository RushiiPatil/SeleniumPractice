package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class e2e {
    public static void main(String[] args) throws InterruptedException {
        WebDriver Driver = new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
        Driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
        Driver.findElement(By.xpath("//a[@value='MAA']")).click();
        Thread.sleep(2000);
        Driver.findElement(By.xpath("(//a[@value='BLR'])[2]")).click();
        Driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
        Driver.findElement(By.cssSelector("input[id*='chk_friendsandfamily']")).click();
        Driver.findElement(By.id("divpaxinfo")).click();
        Thread.sleep(2000);
        int i = 1;
        while (i < 5) {
            Driver.findElement(By.id("hrefIncAdt")).click();

            i++;
        }
        Driver.findElement(By.id("ctl00_mainContent_btn_FindFlights")).click();
    }


    }

