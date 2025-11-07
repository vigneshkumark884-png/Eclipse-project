package com.simpleone.Selenium;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class StatusDpzone {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		
		//driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
		
		
//		driver.get("https://statusdpzone.skyraan.net/");
		
		
	driver.get("https://www.youtube.com/watch?v=_jAnQ9ng_XY&list=PLLS0D9-W-1dln8tK3dmOsaOzuApPQ0OaL&index=6");	
		//driver.manage().window().maximize();
		
		//driver.wait(10000);
	//Thread.sleep(5000);
	
	
driver.findElement(By.xpath("//*[@id='info']/a[1]")).click();



driver.findElement(By.xpath("//*[@id=\'video-title\']")).click();


driver.findElement(By.xpath("//*[@id=\'info\']/a[3]")).click();






//driver.findElement(By.xpath("//*[@id='thumbnail']/yt-image/img")).click();


//driver.findElement(By.name("search_input")).sendKeys("3");
//
//driver.findElement(By.xpath("//section[@class='images_search row']/div[5]/a/div/img")).click();

//section[@class='images_search row']/div[2]/a/div/img

//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(3));
//
//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@id='result']")));
//
//
//List<WebElement> suggestions = driver.findElements(By.xpath("//div[@id='result']//li//div//h6"));
//
//for (WebElement suggestion : suggestions) {
//	
//	
//	
//    if (suggestion.getText().equalsIgnoreCase("I am working on three things now : 1. Myself, 2. My happiness, 3. My money")) {
//    	
//    	
//        suggestion.click(); 
//        System.out.print("yes its happend");
//        break;
//     }else {
//    	 System.out.println(" i am failure");
//     }
//section[@class='images_search row']/div[2]/a/div/img

//
//}
//driver.close();



	}

}
