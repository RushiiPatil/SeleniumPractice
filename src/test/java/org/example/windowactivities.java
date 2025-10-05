package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowactivities {
    public static void main(String[]args){
        WebDriver Driver=new ChromeDriver();
        Driver.manage().window().maximize();
        Driver.get("https://www.google.com/");
        Driver.navigate().to("https://rahulshettyacademy.com/");
        Driver.navigate().back();
        Driver.navigate().forward();
    }
}
