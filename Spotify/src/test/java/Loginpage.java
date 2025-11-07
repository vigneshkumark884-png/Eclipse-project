import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Loginpage {
	
	@SuppressWarnings("deprecation")
	public static void main(String[]args) {
		
		WebDriver driver = new ChromeDriver();
		
		//Webdriver driverfox = new FirefoxDriver();
		
		driver.get("https://open.spotify.com/");
		
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		
		WebElement Loginbutton =driver.findElement(By.xpath("//*[@id=\'global-nav-bar\']/div[3]/div/button[2]"));
		
		Loginbutton.click();
		
		WebElement Loginwithgoogle = driver.findElement(By.name("new-google-icon"));     
//		WebElement LoginwithFacebook = driver.findElement(By.name("new-facebook-icon"));     
//		WebElement Loginwithapple = driver.findElement(By.name("new-apple-icon"));     
//		WebElement Loginwithphone = driver.findElement(By.id("phone-login"));     

		System.out.println("im going to login with google");
		
		Loginwithgoogle.click();
		
		WebElement Email = driver.findElement(By.id("identifierId"));
		
		Email.sendKeys("Vigneshkumark095@gmail.com" + Keys.ENTER);
		
		
		System.out.println("im login with google");

	}

}
