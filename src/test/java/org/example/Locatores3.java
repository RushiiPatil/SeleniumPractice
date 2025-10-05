package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locatores3 {
    public static void main(String[] args) throws InterruptedException {
        //sibling parent transverse
        ChromeDriver Driver=new ChromeDriver();
        Driver.get("https://rahulshettyacademy.com/AutomationPractice/");
        //Thread.sleep(3000);
        System.out.println(Driver.findElement(By.xpath("//header/div/button[1]/following-sibling::button[1]")).getText());
        System.out.println(Driver.findElement(By.xpath(" //header/div/button[1]/parent::div/button[1]")).getText());
;
    }
}
