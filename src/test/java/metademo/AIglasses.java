package metademo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AIglasses {
    public static void main(String[] args) throws InterruptedException {
        WebDriver Driver=new ChromeDriver();
        Driver.get("https://www.meta.com/gb/ai-glasses/shop-all/?utm_productname=ray-ban&utm_source=gg&utm_medium=ps&utm_campaign=22558550157&utm_term=meta%20store&utm_content=752554488957&utm_ad=178879120959&utm_location=9303888&utm_location2&utm_placement=kwd-376536167249&utm_device=c&utm_matchtype=b&utm_feed&utm_adposition&utm_product&ads_rl=9213737374&&gclsrc=aw.ds&gad_source=1&gad_campaignid=22558550157&gbraid=0AAAAAo_xvTkyqOQhF8tjDBj6aT2p7xV6U&gclid=EAIaIQobChMI-6CVyMX5jwMVlqpmAh09cjiJEAAYASAAEgJAB_D_BwE");
        Thread.sleep(1000);
        Driver.findElement(By.className("_9ucj")).click();


    }

}
