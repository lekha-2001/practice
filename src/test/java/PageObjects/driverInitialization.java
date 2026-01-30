package PageObjects;

import Util.OptionsClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class driverInitialization {
    FileInputStream fis= new FileInputStream(System.getProperty("user.dir")+ "//src//test//resources//global.properties");
    Properties prop = new Properties();
    prop.load(fis);
    String url=prop.getProperty("QAurl");
    OptionsClass optionsClass;
    public driverInitialization(OptionsClass optionsClass) throws FileNotFoundException {
        this.optionsClass=optionsClass;
    }
     public  WebDriver initDriver() {
         System.setProperty("webdriver.chrome.driver", "C:/Users/karrsri/Downloads/chromedriver-win64/chromedriver-win64/chromedriver.exe");
         optionsClass.driver = new ChromeDriver();
         optionsClass.driver.get(url);
         return optionsClass.driver;
     }

}
