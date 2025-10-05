package org.example;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.List;

public class GreenKArt {
    public static void main(String[] args) {
        WebDriver Driver=new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/seleniumPractise/#/");
        String[] item={"Brocolli","Cucumber"};
        List<WebElement> product =Driver.findElements(By.cssSelector("h4.product-name"));
        int count = 0;
        for (int i = 0;i<product.size(); i++){
             String[] name=product.get(i).getText().split("-");
            String formate=name[0].trim();
            List itemlist= Arrays.asList(item);

            if (itemlist.contains(formate)){

                Driver.findElements(By.xpath("//div[@class='product-action']")).get(i).click();
                count++;

                // Stop loop when all items are added
                if (count == item.length) {
                    break;
            }
        }


    }}}

