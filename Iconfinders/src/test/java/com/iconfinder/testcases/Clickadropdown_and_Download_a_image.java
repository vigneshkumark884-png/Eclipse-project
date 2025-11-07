package com.iconfinder.testcases;

import java.time.Duration;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.iconfinder.utility.Browserfactory;

public class Clickadropdown_and_Download_a_image extends Browserfactory {

    public void test(WebDriver driver) {
        System.out.println("Starting the test...");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click dropdown and select option
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.id("dropdownMenuButton1")));
        dropdown.click();
        dropdown.sendKeys("moto" + Keys.ENTER + Keys.DOWN + Keys.DOWN + Keys.DOWN + Keys.DOWN + Keys.ENTER);

//        WebElement motoOption = wait.until(ExpectedConditions.elementToBeClickable(
//                By.xpath("//ul[@class='dropdown-menu']//a[contains(text(), 'moto')]")));
//        motoOption.click();
        System.out.println("Dropdown option selected.");

        // Click on a specific moto icon
        WebElement selectMotoIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("/html/body/div/main/section/div/div/div/div/div/a")));
        selectMotoIcon.click();
        System.out.println("Moto icon selected.");

        // Select a needed icon
        WebElement selectNeedIcon = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//*[@id='filter_res']/div[3]/div")));
        selectNeedIcon.click();
        System.out.println("Need icon selected.");

        // Increase or decrease icon size
        adjustIconSize(driver, wait, true);  // Increase
        adjustIconSize(driver, wait, false); // Decrease

        // Download PNG
        WebElement pngDownload = wait.until(ExpectedConditions.elementToBeClickable(By.id("downloadpng")));
        pngDownload.click();
        System.out.println("PNG downloaded.");

        // Select and download other formats
        downloadFile(driver, wait, "downloadjpeg");
        downloadFile(driver, wait, "downloadsvg");

        // Use color picker
        setColorPicker(driver, "#00FF00");

        // Interact with search bar and send input
        WebElement searchBar = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("/html/body/div/main/div[1]/div/div/div/form")));
        sendKeysWithJS(driver, searchBar, "Vicky");
        System.out.println("Search input set.");

        // Handle alerts (if any)
        handleAlert(driver);

        // Close modal if displayed
        closeModal(driver, wait);
    }

    private void adjustIconSize(WebDriver driver, WebDriverWait wait, boolean increase) {
        String buttonId = increase ? "increase" : "decrease";
        try {
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(By.id(buttonId)));
            button.click();
            System.out.println((increase ? "Increase" : "Decrease") + " button clicked.");
        } catch (Exception e) {
            System.out.println((increase ? "Increase" : "Decrease") + " button not clickable.");
        }
    }

    private void downloadFile(WebDriver driver, WebDriverWait wait, String downloadButtonId) {
        try {
            WebElement downloadButton = wait.until(ExpectedConditions.elementToBeClickable(By.id(downloadButtonId)));
            downloadButton.click();
            System.out.println(downloadButtonId + " clicked.");
        } catch (Exception e) {
            System.out.println("Failed to download using " + downloadButtonId);
        }
    }

    private void setColorPicker(WebDriver driver, String color) {
        try {
            WebElement colorPicker = driver.findElement(By.id("customColorPicker"));
            colorPicker.click();

            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("document.querySelector('input[type=color]').value='" + color + "';");
            System.out.println("Color picker set to " + color);
        } catch (Exception e) {
            System.out.println("Failed to set color picker.");
        }
    }

    private void sendKeysWithJS(WebDriver driver, WebElement element, String value) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].value='" + value + "';", element);
            js.executeScript("arguments[0].dispatchEvent(new Event('input', { bubbles: true }));", element);
            js.executeScript("arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", element);
            System.out.println("Value '" + value + "' set for element.");
        } catch (Exception e) {
            System.out.println("Failed to set value using JavaScript.");
        }
    }

    private void handleAlert(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
            System.out.println("Alert accepted.");
        } catch (NoAlertPresentException e) {
            System.out.println("No alert to handle.");
        }
    }

    private void closeModal(WebDriver driver, WebDriverWait wait) {
        try {
            WebElement closeButton = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//*[@id='exampleModal']/div/div/div[2]/button")));
            closeButton.click();
            System.out.println("Modal closed.");
        } catch (Exception e) {
            System.out.println("Modal not displayed or could not be closed.");
        }
    }
}








//package com.iconfinder.testcases;

//
//import java.time.Duration;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.Keys;
//import org.openqa.selenium.NoAlertPresentException;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//import org.openqa.selenium.Alert;
//
//import com.iconfinder.utility.Browserfactory;
//
//public class Clickadropdown_and_Download_a_image extends Browserfactory {
//
//	public void test(WebDriver driver) {
//		System.out.println("Did i come here");
//
//		WebElement clickdrop = driver.findElement(By.id("dropdownMenuButton1"));
//
//
//		clickdrop.sendKeys("moto" + Keys.ENTER + Keys.DOWN + Keys.DOWN + Keys.DOWN + Keys.DOWN + Keys.ENTER);
//
//
//		System.out.println("Did i come here");
//
//		WebElement Selectmotoicon = driver.findElement(By.xpath("/html/body/div/main/section/div/div/div/div/div/a"));
//
//		Selectmotoicon.click();
//
//		WebElement selectneedicon = driver.findElement(By.xpath("//*[@id=\'filter_res\']/div[3]/div"));
//
//		selectneedicon.click();
//
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		// increase the icon size
//
//		WebElement ww = null;
//
//		WebElement decrease = null;
//
//		boolean isClickincrease = false;
//		boolean isClickdecrease = false;
//
//		for (int attempts = 0; attempts < 5; attempts++) {
//			try {
//				ww = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id='increase']")));
//				isClickincrease = true;
//
//				if (attempts == 2) {
//					isClickdecrease = true;
//					break;
//				}
//
//				if (isClickincrease && ww != null) {
//
//					ww.click();
//					System.out.println("'Increase' button clicked successfully");
//				} else {
//					System.out.println("'Increase' button could not be interacted with after multiple attempts.");
//				}
//				decrease = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"decrease\"]")));
//
//				if (isClickdecrease && decrease != null) {
//
//					decrease.click();
//					System.out.println("'Decrease' button clicked successfully");
//				} else {
//					System.out.println("'Decrease' button could not be interacted with after multiple attempts.");
//				}
//
//			} catch (Exception e) {
//				System.out.println("Attempt " + (attempts + 1) + ": Waiting for 'increase' button to be clickable...");
//			}
//		}
//
//		if (isClickdecrease = true) {
//			for (int attempt = 0; attempt < 5; attempt++) {
//				try {
//					decrease = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"decrease\"]")));
//
//					if (attempt == 1) {
//
//						break;
//					}
//
//					if (isClickdecrease && decrease != null) {
//
//						decrease.click();
//						System.out.println("'Decrease' button clicked successfully");
//					} else {
//						System.out.println("'Decrease' button could not be interacted with after multiple attempts.");
//					}
//
//				} catch (Exception e) {
//					System.out
//							.println("Attempt " + (attempt + 1) + ": Waiting for 'increase' button to be clickable...");
//				}
//			}
//		}
//
//		WebElement PNGdownload = driver.findElement(By.id("downloadpng"));
//		PNGdownload.isDisplayed();
//
//		
//		if (PNGdownload.isDisplayed()) {
//			PNGdownload.click();
//
//		} else {
//			System.out.println("Something not correct");
//		}
//
//		close(driver);
//
//		WebElement Iconpage = driver.findElement(By.xpath("/html/body/div/section/div/div/div[3]/div[1]/a"));
//
//		if (Iconpage.isDisplayed()) {
//			Iconpage.click();
//		} else {
//			System.out.println("Something not correct");
//
//		}
//
//		WebElement Iconcategory = driver.findElement(By.xpath("//*[@id=\"src\"]/div[4]/a/div/div/div/div[1]"));
//
//		Iconcategory.click();
//		WebElement Iconcategoryselect = driver
//				.findElement(By.xpath("/html/body/div/main/section/div/div/div/div/div/a/div/div/div/div[2]"));
//
//		Iconcategoryselect.click();
//
//		WebElement filterfreeradiobutton = driver.findElement(By.xpath("//*[@id=\"free\"]"));
//
//		if (filterfreeradiobutton.isSelected()) {
//			System.out.println("The field is already selected");
//		} else {
//			filterfreeradiobutton.click();
//		}
//
//		WebElement selecticon = driver.findElement(By.xpath("//*[@id=\'filter_res\']/div[1]/div"));
//
//		selecticon.click();
//
//		try {
//			WebElement releatedicon = wait.until(ExpectedConditions
//					.elementToBeClickable(By.xpath("//*[@id=\"exampleModal\"]/div/div/div[4]/div/div[1]/div/div")));
//			releatedicon.click();
//		} catch (Exception e) {
//			System.out.println("There is some error");
//		}
//
//		WebElement downloadjpeg = driver.findElement(By.xpath("//*[@id=\"downloadjpeg\"]"));
//
//		if (downloadjpeg.isDisplayed()) {
//			downloadjpeg.click();
//		} else {
//			System.out.println("Downoa");
//		}
//		WebElement downloadsvg = driver.findElement(By.xpath("//*[@id=\"downloadsvg\"]"));
//
//		if (downloadsvg.isDisplayed()) {
//			downloadsvg.click();
//		} else {
//			System.out.println("Downoa");
//		}
//		
//		
//		
//		
//		WebElement colorpicker = driver.findElement(By.id("customColorPicker"));
//		
//		colorpicker.click();
//		
//		System.out.println("Colorpicker");
//		
//		// Open the color picker popup
//		WebElement colorPickerTrigger = driver.findElement(By.cssSelector("#customColorPicker")); // Update selector based on your DOM
//		
//		colorPickerTrigger.click();
//
//		// Use JavaScript to set a custom color
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		
//		js.executeScript("document.querySelector('input[type=color]').value = '#00FF00';" ); // Set color to green
//		
//		close(driver);
//		
//		
//		WebElement searchdropdown = driver.findElement(By.xpath("/html/body/div/main/div[1]/div/div/div/form/div/div/div"));
//		
//		searchdropdown.click();
//		
//		
//		WebElement dropdownlist = driver.findElement(By.xpath("/html/body/div/main/div[1]/div/div/div/form/div/div/div/ul/div/div[6]"));
//		//driver.findElement(By.xpath("//*[@id=\"exampleModal\"]/div/div/div[3]/div")).click();
//
//		dropdownlist.click();
//
//           // Interact with the dialog via JavaScript if it is in a shadow DOM
//          
//		System.out.println("Hiii this is ");
//		
//	
//		
//		
//		
//		
//		System.out.println("Hiii this what can i do ");
//		
//		try {
//			Thread.sleep(3000l);
//			WebElement searchbar = driver.findElement(By.xpath("/html/body/div/main/div[1]/div/div/div/form"));
//			//searchbar.click();
//		
//			System.out.println("ccccc ");
//	
//			if (searchbar.isDisplayed()) {	  
//				System.out.println("Element is visible!");
//				//((JavascriptExecutor) driver).executeScript("arguments[0].value='vicky';", searchbar);
//			    //searchbar.sendKeys("Your Input");
//				
//				JavascriptExecutor jss = (JavascriptExecutor) driver;
//
//				// Set the value
//				jss.executeScript("arguments[0].value='Vicky;", searchbar);
//
//				// Trigger input and change events
//				jss.executeScript("arguments[0].dispatchEvent(new Event('vicky', { bubbles: true })); arguments[0].dispatchEvent(new Event('change', { bubbles: true }));", searchbar);
//
//			    
//			} else {
//			    System.out.println("Element not visible!");
//			}
//		System.out.println("we received the data ");
//
//		} catch (InterruptedException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//		//WebElement searchbar = driver.findElement(By.cssSelector("#query"));
//		
//		
//
//	
//	
//
//	}
//
//	
//	
//	
//	public void close(WebDriver driver) {
//WebElement close = driver.findElement(By.xpath("//*[@id=\'exampleModal\']/div/div/div[2]/button"));
//		
//		if (close.isDisplayed()) {
//			close.click();
//		} else {
//			System.out.println("Something not correct");
//
//		}
//	}
//	
//	
//	
//	public void Alert(WebDriver driver) {
//		try {
//
//			// System.out.println(driver.getPageSource());
//
//			Alert alert = driver.switchTo().alert();
//
//			alert.accept();
//
//			System.out.println("Alert accepted.");
//		} catch (NoAlertPresentException e) {
//
//			System.out.println("No alert to handle.");
//		}
//
//	}
//}
