package flipkart;

import java.util.Properties;

import org.openqa.selenium.WebDriver;

public class Login_Signup extends MainPage{
	
	
	public void Login(WebDriver driver , Properties pro) {
		
String email =pro.getProperty("Email");
String password =pro.getProperty("loginpassword");


		
	}
	public void Signup(WebDriver driver , Properties pro) {
		
		String email =pro.getProperty("Email");
		String User_NAme =pro.getProperty("User_NAme");
		String renterpassword =pro.getProperty("renterpassword");
		String newpassword =pro.getProperty("newpassword");
		
		
		
	}

}
