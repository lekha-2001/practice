package PageObjects;

import Util.OptionsClass;
import org.openqa.selenium.By;

public class OffersPage {

    OptionsClass optionsClass;
    public OffersPage(OptionsClass optionsClass){
        this.optionsClass=optionsClass;
    }
    By search= By.xpath("//input[@type='search']");
    By product1= By.xpath("//table/tbody/tr/td[starts-with(text(),'Tom')]");
    public void searchItem(String name)
    {
        optionsClass.driver.findElement(search).sendKeys(name);
    }
    public String productName1()
    {
        return optionsClass.driver.findElement(product1).getText();
    }
}

