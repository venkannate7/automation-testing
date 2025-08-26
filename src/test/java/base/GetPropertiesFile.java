package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class GetPropertiesFile {

	public static void main(String[] args) throws IOException {

		
		File fil = new File("C:\\Users\\User\\eclipse-workspace\\TestAutomationProject\\src\\test\\resources\\configfiles\\config.properties");
		FileInputStream fis = new FileInputStream(fil);
		
		Properties prop=new Properties();
		prop.load(fis);
		System.out.println(prop.get("browser"));
	}

}
