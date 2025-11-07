package Sandhai;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.decorators.WebDriverDecorator;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import net.bytebuddy.dynamic.TypeResolutionStrategy.Passive;

public class sandhaiopen {

	public static void main(String[] args) throws InterruptedException {

		ChromeDriver driver = new ChromeDriver();

		driver.manage().deleteAllCookies();

		ChromeOptions options = new ChromeOptions();
		options.addArguments("--no-first-run");
		options.addArguments("--start-maximized");
		options.addArguments("--incogito");

		// WebDriver driver = new ChromeDriver(options);

//        // Open Chrome settings page to clear browsing data
//        driver.get("chrome://settings/clearBrowserData");

		Filereaderpage reader = new Filereaderpage();

		reader.pagereader();

		// register page
		Register_page obj = new Register_page();

		// reader.

		driver.manage().window().fullscreen();

		driver.get("https://sandhai.skyraan.net/");

		// Scroll from top to bottom after opening the page
		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		WebElement wishlist = driver.findElement(By.xpath("//*[@id=\"root\"]/nav/div[2]/div[2]"));
		WebElement Chat = driver.findElement(By.xpath("//*[@id=\"root\"]/nav/div[2]/div[3]"));
		WebElement Notification = driver.findElement(By.xpath("//*[@id=\"root\"]/nav/div[2]/div[4]"));
		WebElement HomeButton = driver.findElement(By.xpath("//*[@id=\"root\"]/nav/div[2]/div[1]/div"));
		WebElement Postbutton_holder = driver.findElement(By.xpath("//*[@id=\"root\"]/nav/div[3]/div[1]/div"));

		wishlist.click();

//        WebElement message = driver.findElement(By.xpath("//*[@id=\"root\"]/div[3]/div/p"));
//        
//        String favmessage =message.getText();

		String favmessage = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div[3]/div/p")))
				.getText();

		String Nodata_in_favorite = "No items in your wishlist yet. Start exploring and add your favorites!";

		if (favmessage.contentEquals(Nodata_in_favorite)) {

			Chat.click();

		} else {
			System.out.println("Without login data is appeared");

		}

		// WebElement
		// chatnodatamessage=driver.findElement(By.xpath("//*[@id=\"root\"]/div[3]/div/p"));
		// String chatnodatamessages = chatnodatamessage.getText();

		String chatnodatamessages = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div[3]/div/p")))
				.getText();

		String chatnodata = "You haven't chatted with anyone so far";

		if (chatnodatamessages.contentEquals(chatnodata)) {
			Notification.click();
		} else {
			System.out.println("Without login data is appeared");

		}

// WebElement notficationnodatamessage=driver.findElement(By.xpath("//*[@id=\"root\"]/div[3]/div/div/div/p"));
//        
//        String notfica_nodatamessages = notficationnodatamessage.getText();
		String notfica_nodatamessages = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"root\"]/div[3]/div/div/div/p")))
				.getText();

		String Notnodata = "Check back later for updates.";

		if (notfica_nodatamessages.contentEquals(Notnodata)) {

			HomeButton.click();
		} else {
			System.out.println("Without login data is appeared");

		}

		// Scroll again (optional)
		js.executeScript("window.scrollTo(0, document.body.scrollHeight);");

		// Scroll slowly
		for (int i = 0; i < 5; i++) {
			js.executeScript("window.scrollBy(0, 500);");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} // pause 1 second
		}

		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", Postbutton_holder);
		try {
			Thread.sleep(1500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		// driver.quit();
		Postbutton_holder.click();

		try {
			Thread.sleep(1500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		By popupLocator = By
				.cssSelector("body > div:nth-child(2) > div > div.ant-modal-wrap > div > div:nth-child(1) > div"); // Replace
																													// with
																													// actual
																													// popup
																													// XPath

		boolean Display = driver.findElement(popupLocator).isDisplayed();

		boolean size = driver.findElements(popupLocator).size() > 0;

		System.out.println("is visible" + Display + size);

		boolean isPopupVisible = driver.findElements(popupLocator).size() > 0
				&& driver.findElement(popupLocator).isDisplayed();

		if (isPopupVisible) {

			System.out.println("Popup is visible.");

			WebElement mobile_click = driver.findElement(By.xpath("//*[@id=\"phone\"]"));

			mobile_click.click();

			mobile_click.sendKeys(reader.Mobile_number());

			System.out.println("Number uploaded successfully");

			// WebElement password_click =
			// driver.findElement(By.xpath("//*[@id=\"password\"]"));
			WebElement password_click = driver.findElement(By.xpath("//input[@id='password']"));

			password_click.click();

			password_click.sendKeys(reader.password());

			String pass = password_click.getAttribute("value");

			System.out.println(pass);

			System.out.println("Password uploaded successfully");

			System.out.println("xpath" + reader.popuplogin_xpath());

			driver.findElement(By.xpath(reader.popuplogin_xpath())).click();

			Thread.sleep(1000l);

			password_click.click();

			// this method is used to clear the password value
			JavascriptExecutor sjs = (JavascriptExecutor) driver;
			sjs.executeScript("arguments[0].value = '';", password_click);

			// notes
			// to remove last 3char
			// js.executeScript("arguments[0].value = arguments[0].value.slice(0, -3);",
			// passwordField);

			// to remove First 3char
			// js.executeScript("arguments[0].value = arguments[0].value.slice(3);",
			// passwordField);

			// to remove middle char

//            js.executeScript(`
//            		  let v = arguments[0].value;
//            		  arguments[0].value = v.slice(0, 3) + v.slice(6);
//            		`, passwordField);

			// This method in java

//            String value = passwordField.getAttribute("value");
//            String modified = value.substring(0, value.length() - 3); // removes last 3 chars
//            passwordField.clear();
//            passwordField.sendKeys(modified);

			System.out.println(" it cleard ");

			password_click.sendKeys(reader.Incorrectpassword());

			driver.findElement(By.xpath(reader.popuplogin_xpath())).click();

			driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div[1]/div/button")).click();

		} else {

			System.out.println("Popup is NOT visible.");
		}
		
		//obj.register(driver, reader);

	}
}
