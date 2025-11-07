package Sandhai;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class Filereaderpage {
	
	Properties pro;
	
	public void pagereader() {
		
		FileInputStream file = null;
		try {
		file = new  FileInputStream("./config.properties");
		} catch (FileNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		pro = new Properties();
		
		try {
			pro.load(file);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public String Mobile_number() {
		return pro.getProperty("Mobile_number");
	}
	
	public String password() {
		return pro.getProperty("password");
	}
	public String Incorrectpassword() {
		return pro.getProperty("Incorrect_password");
	}

	public String popuplogin_xpath() {
		return pro.getProperty("popuplogin_xpath");
	}

	public String register_popup_button() {
		return pro.getProperty("register_popup_button");
	}
	
	public String register_popup_name() {
		return pro.getProperty("register_popup_name");
	}
	public String register_popup_phonenumber() {
		return pro.getProperty("register_popup_phonenumber");
	}
	public String register_popup_password() {
		return pro.getProperty("register_popup_password");
	}
	public String register_popup_register() {
		return pro.getProperty("register_popup_register");
	}
	public String register_popup_Login() {
		return pro.getProperty("register_popup_Login");
	}
	public String register_popup_close() {
		return pro.getProperty("register_popup_close");
	}


}
