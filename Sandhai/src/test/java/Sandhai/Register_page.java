package Sandhai;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Register_page extends sandhaiopen {

	public void register(WebDriver driver, Filereaderpage reader) {

		System.out.println("I Came to register page");

		// click register button

		WebElement register_button = driver.findElement(By.xpath(reader.register_popup_button()));

		register_button.click();

		WebElement register_phonenumber = driver.findElement(By.xpath(reader.register_popup_phonenumber()));
		WebElement register_password = driver.findElement(By.xpath(reader.register_popup_password()));
		WebElement register_Login = driver.findElement(By.xpath(reader.register_popup_Login()));
		WebElement register_close = driver.findElement(By.xpath(reader.register_popup_close()));

		// Wait up to 10 seconds for the element to appear
		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		// WebElement nameInput =
		// wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("name")));

		WebElement register_name = driver.findElement(By.id("name"));

		register_name.click();
		register_name.sendKeys("name");

		register_phonenumber.click();
		register_phonenumber.sendKeys("hfdsfhkdkd");
		register_phonenumber.sendKeys("787888770");
		register_password.click();
		register_password.sendKeys("Vicky@12345");

	}

}
