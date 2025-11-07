package com.simpleone.Selenium;

import java.awt.Desktop.Action;
import java.awt.RenderingHints.Key;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Run {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//System.setProperty("webdriver.chrome.driver", "c");
		
		WebDriver driver = new ChromeDriver();
		
		//Actions act= new Actions(driver);
		
		driver.get("https://www.google.co.in/");
		
		Actions act= new Actions(driver);
		
		

		
		
		driver.findElement(By.name("q")).sendKeys("hi");
		
		//to delete A;; Cookies
		driver.manage().deleteAllCookies();
		
		// to set display size
		driver.manage().window().setSize(new Dimension(800,800));
		// to set display position
		driver.manage().window().setPosition(new Point(400,100));
		// to set display size maximum
		driver.manage().window().maximize();
		
	WebElement EL= 	driver.findElement(By.xpath("//*[@id=\"c7mM1c\"]/div[1]/span"));
	
	act.moveToElement(EL).click();
		//driver.findElement(By.cssSelector(".MV3Tnb")).click();
		

		//tagname[@attriute='value']
		
		//tagname[attriute='value']
		
	//.q
				
		
		
		

	}

}
