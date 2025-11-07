package flipkart;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;



public class MainPage {
	
	
	

	@SuppressWarnings({ "deprecation" })
	public static void main (String[]arg) {
		
		
		Login_Signup obj = new Login_Signup();
		
		FileInputStream File = null ;
		
		try {
			File = new FileInputStream("./Configurations/Config.properties");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		Properties pro = new Properties();
		
		try {
		 pro.load(File);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		String browser =pro.getProperty("browser");
		String url = pro.getProperty("Url");
		 System.out.println(url);
		
		
		
		
		
		ChromeOptions options = new ChromeOptions();
		
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(30,TimeUnit.SECONDS);	
		
		driver.get(url);
		
		obj.Login(driver,pro);
		
		
		
		
		
	}

	

}
