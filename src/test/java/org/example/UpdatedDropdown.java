package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class UpdatedDropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver Driver=new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Driver.findElement(By.id("ctl00_mainContent_view_date1")).click();
        Driver.findElement(By.cssSelector(".ui-state-default.ui-state-active")).click();
        Driver.findElement(By.cssSelector("input[id*='chk_friendsandfamily']")).click();
        Assert.assertTrue(  Driver.findElement(By.cssSelector("input[id*='chk_friendsandfamily']")).isSelected());
        Driver.findElement(By.id("divpaxinfo")).click();
        Thread.sleep(2000);
       int i=1;
        while (i<5) {
        Driver.findElement(By.id("hrefIncAdt")).click();

         i++;
        }
        Driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_1")).click();
        System.out.println(Driver.findElement(By.id("Div1")).getDomAttribute("style"));
        Driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
        System.out.println(Driver.findElement(By.id("Div1")).getDomAttribute("style"));
        System.out.println(Driver.findElement(By.id("ctl00_mainContent_view_date2")).isEnabled());
        if (Driver.findElement(By.id("Div1")).getDomAttribute("style").contains("1")){
            System.out.println("is enab");
        }
        else {
            System.out.println("is disable");
        }
    }
}
