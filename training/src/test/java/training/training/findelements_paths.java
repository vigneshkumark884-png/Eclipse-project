package training.training;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class findelements_paths {
	
	@SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.manage().timeouts().implicitlyWait(25, TimeUnit.SECONDS);
		
		driver.get("https://iconfinder.preggyzone.com/");
		
		// Find element By ID & Just A click
		

		//WebElement search = driver.findElement(By.id("search"));
		
		
		//Find element By ID 
		
		WebElement search = driver.findElement(By.xpath("//*[@id=\"search\"]"));
		
		search.click();
		// Find element By ID & Just A click and enter the data in thr text field
		
		// here we used Switchto to change the control & Active Element means the clicked or active portion
		
	WebElement searchclick =	driver.switchTo().activeElement();
	
	searchclick.sendKeys("i am " + Keys.ENTER);
	
	
	//searchclick.click();
		
		
		
	// Find element By Name & Just A click

		
		
		
	
		
	}
	
}
