package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class sleniumbasic {

    public static void main(String[] args){
        //System.setProperty("webdriver.edge.driver", "C:\\Users\\admin\\Downloads\\edgedriver_win64\\msedgedriver.exe");
        WebDriver Driver=new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/");
        String title = Driver.getTitle();
        System.out.println(title);
        System.out.println(Driver.getCurrentUrl());
        Driver.close();
}}
