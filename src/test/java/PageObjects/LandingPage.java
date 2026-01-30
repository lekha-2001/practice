package PageObjects;

import Util.OptionsClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LandingPage {
    OptionsClass optionsClass;
    public LandingPage(OptionsClass optionsClass){
        this.optionsClass=optionsClass;
    }
    By search= By.xpath("//input[@type='search']");
    By product= By.xpath("//h4[normalize-space()='Tomato - 1 Kg']");
    public void searchItem(String name)
    {
        optionsClass.driver.findElement(search).sendKeys(name);
    }
    public String productName()
    {
        return optionsClass.driver.findElement(product).getText();
    }


}
