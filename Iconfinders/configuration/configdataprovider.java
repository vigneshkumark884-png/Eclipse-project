package Iconfinders.Iconfinders;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class configdataprovider {

	Properties pro;

	public configdataprovider() throws IOException {
		File src = new File("./configuration/config.properties");

		try {
			FileInputStream file = new FileInputStream(src);
			pro = new Properties();

			pro.load(file);

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public String getbrowser() {
		return pro.getProperty("broswer");
	}

	public String geturl() {
		return pro.getProperty("url");
	}

}
