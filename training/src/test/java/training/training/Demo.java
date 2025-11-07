package training.training;

import java.awt.RenderingHints.Key;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.time.Duration;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class Demo {

    @SuppressWarnings("deprecation")
	public static void main(String[] args) throws InterruptedException {
    	
        // Set up WebDriverManager
       // WebDriverManager.chromedriver().setup();

        // Configure Chrome options
        ChromeOptions options = new ChromeOptions();

        // Initialize WebDriver
        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

        
        
        JavascriptExecutor js = (JavascriptExecutor) driver;
      
        
        
        try {
            // Delete all cookies
            driver.manage().deleteAllCookies();
            driver.manage().window().maximize();
            // Open the target website
            driver.get("https://iconfinder.preggyzone.com/");

            // Wait until the dropdown button is visible and clickable
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
          //  wait.until(ExpectedConditions.elementToBeClickable(By.id("dropdownMenuButton1")));

            // Click the dropdown button
            driver.findElement(By.id("dropdownMenuButton1")).click();
        } catch (Exception e) {
            // Print any errors for debugging
            e.printStackTrace();
        } finally {
        	
        	driver.findElement(By.xpath("/html/body/section[1]/div/div/div[3]/div[1]/div/ul/li[4]/a")).click();
        	System.out.println("1");
            // Close the browser
          //  driver.quit();
        }
 
    	
        
      driver.findElement(By.xpath("/html/body/section[2]/div/div/div/div/div/a/div")).click();
      System.out.println("2");
      driver.findElement(By.xpath("//*[@id=\"free\"]")).click();
      System.out.println("3");
      driver.findElement(By.xpath("//*[@id=\"Filled\"]")).click();
      driver.findElement(By.xpath("//*[@id=\"filter_res\"]/div[1]/div")).click();
      System.out.println("4");
      
     // driver.findElement(By.xpath("//*[@id=\"customColorPicker\"]")).click();
      
     // WebElement colorPicker = driver.findElement(By.cssSelector(".customize-color")); // Replace with your locator

//      colorPicker.sendKeys("#ff0000");
//      String selectedColor = colorPicker.getAttribute("value");
//      System.out.println("Selected Color: " + selectedColor);
      Thread.sleep(3000l);
      System.out.println("5");
      driver.findElement(By.xpath("//*[@id=\"exampleModal\"]/div/div/div[4]/div/div[1]/div/div[1]/div/div")).click();
      System.out.println("6");
     // driver.findElement(By.xpath("//*[@id=\"increase\"]")).click();
      //driver.findElement(By.xpath("//*[@id=\"increase\"]")).click();
     // driver.findElement(By.xpath("//*[@id=\"increase\"]")).click();
    WebElement url=  driver.findElement(By.xpath("//*[@id=\"copylink\"]"));
    
    url.click();
    
  
    
  String copiedText = getClipboardContents();
  
  System.out.println(copiedText);
    
   
    Thread.sleep(3000l);
    //System.out.println(Name);
    
      
      js.executeScript("window.open();");
            
      ArrayList<String> tabs = new ArrayList<>(driver.getWindowHandles());
    driver.switchTo().window(tabs.get(1));
       driver.get(copiedText);
      
//      driver.findElement(By.xpath("//*[@id=\"filter_res\"]/div[1]/div")).click();
//      driver.findElement(By.xpath("//*[@id=\"filter_res\"]/div[1]/div")).click();
//      
//      
//      
      
    }


// Method to get the clipboard contents
private static String getClipboardContents() {
    try {
        Toolkit toolkit = Toolkit.getDefaultToolkit();
        Clipboard clipboard = toolkit.getSystemClipboard();
        return (String) clipboard.getData(DataFlavor.stringFlavor);
    } catch (Exception e) {
        e.printStackTrace();
        return "";
    }
}}
