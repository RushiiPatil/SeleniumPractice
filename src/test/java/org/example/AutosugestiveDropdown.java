package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class AutosugestiveDropdown {
    public static void main(String[] args) throws InterruptedException {
        WebDriver Driver=new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
        Driver.findElement(By.id("autosuggest")).sendKeys("ind");
        Thread.sleep(2000);
        List<WebElement> options=Driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
        for (WebElement option:options){
            if(option.getText().equalsIgnoreCase("india")){
                option.click();
                break;

            }
        }
    }
}
