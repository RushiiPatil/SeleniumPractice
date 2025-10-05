package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class staticdropdown {
    public static void main(String []args){
        WebDriver Driver=new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        WebElement Static=Driver.findElement(By.id("ctl00_mainContent_DropDownListCurrency"));

        Select Drop=new Select(Static);
        Drop.selectByIndex(2);
        System.out.println(Drop.getFirstSelectedOption().getText());

    }
}
