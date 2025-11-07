package com.iconfinder.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.iconfinder.testcases.Clickadropdown_and_Download_a_image;

public class Browserfactory {

	@SuppressWarnings("deprecation")
	public static void main(String[] args) {

		WebDriver driver = null;

		Clickadropdown_and_Download_a_image Obj = new Clickadropdown_and_Download_a_image();
		
	

		FileInputStream files = null;
		try {
			files = new FileInputStream("./configuration/config.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		Properties pros = new Properties();

		try {
			pros.load(files);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		String browser = pros.getProperty("Browser");
		
		String url = pros.getProperty("url");

		  ChromeOptions options = new ChromeOptions();
		  options.addArguments("--disable-notifications"); // Disables notifications
	        options.addArguments("--disable-popup-blocking"); // Disables popup blocking
	        options.addArguments("--disable-extensions"); // Disable browser extensions
	        
		  // Create preferences map
//	        Map<String, Object> prefs = new HashMap<>();
//	        
//	        prefs.put("profile.default_content_setting_values.notifications", 1); // 1 = Allow, 2 = Block

	        // Add preferences to ChromeOptions
	      //  options.setExperimentalOption("prefs", prefs);
	        
	        
		if (browser.equalsIgnoreCase("Chrome")) {

			driver = new ChromeDriver(options);

		} else if (browser.equalsIgnoreCase("Firefox")) {

			driver = new FirefoxDriver();
		}

		else if (browser.contains("Internetexplorer")) {

			driver = new InternetExplorerDriver();
		}

		else {

			System.out.println("Pls use other broswer");
		}
		
		

		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
		Obj.test(driver);
		// quit(driver);

	}
	
	public void explicity (WebDriver driver) {
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 }

	public static void quit(WebDriver driver) {

		driver.quit();
		System.out.println("I Quit this Site");
	}
}
