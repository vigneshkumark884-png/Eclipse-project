package com.simpleone.Selenium;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Test {

	public static void main(String[] args) {
		
		// to control chrome settings
		
        ChromeOptions options = new ChromeOptions();
        //Creates an instance of ChromeOptions, which is used to customize Chrome browser settings 
        //when it's launched through Selenium.

		// TODO Auto-generated method stub
		
		Map<String, Object> prefs = new HashMap<>();
		
//		Initializes a HashMap to store key-value pairs for Chrome preferences. 
//		This map will store browser settings that you want to apply.
		
        prefs.put("profile.default_content_setting_values.media_stream_mic", 2); 
        
        options.setExperimentalOption("prefs", prefs);

		
		WebDriver driver = new ChromeDriver(options);
		
		 JavascriptExecutor js = (JavascriptExecutor) driver;
//	        js.executeScript("window.localStorage.clear();");
//	        js.executeScript("window.sessionStorage.clear();");
		
		driver.get("https://www.google.co.in/");
		
		driver.manage().window().maximize();
		
		driver.findElement(By.name("q")).sendKeys("hi");
		
		driver.findElement(By.xpath("//div[@jscontroller='unV4T']")).click();
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		driver.findElement(By.xpath("//*[@id=\'spchb\']")).click();
		
		driver.findElement(By.name("q")).clear();

		driver.findElement(By.name("q")).sendKeys("Apache 160");
		
		driver.findElement(By.name("q")).click();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		//driver.findElement(By.xpath("//*[@id=\'yDmH0d\']/c-wiz/div/div/c-wiz/div/div/div/div[2]/div[2]/button")).click();
		
		
	
		
		driver.findElement(By.xpath("//*[@id=\'Alh6id\']/div[1]/div/ul/li[4]/div/div[2]")).click();
		
		
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	        js.executeScript("scrollBy(0, 1500)");  
		
	    	try {
				Thread.sleep(3000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	WebElement name = driver.findElement(By.xpath("//div[@id='search']"));
	
String text=name.getText();

System.out.println(text);

	if(text.contains("TVS Apache RTR 160 4V Price - Mileage, Images, Colours")) {
		
		System.out.print("vicky");
		name.click();
		
		
		
	}else 
		
	{
		driver.quit();
	}

	
	try {
		Thread.sleep(3000);
	} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	
	driver.navigate().back();
	
	
	try {
	Thread.sleep(3000);
} catch (InterruptedException e) {
	// TODO Auto-generated catch block
	e.printStackTrace();
	}
	
	
driver.findElement(By.name("q")).clear();


driver.findElement(By.name("q")).sendKeys("Vicky");


driver.findElement(By.name("q")).click();
//	
	//driver.findElement(By.xpath(""));
	
		//driver.switchTo().alert().dismiss();

	}

}
