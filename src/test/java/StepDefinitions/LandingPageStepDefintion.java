package StepDefinitions;

import PageObjects.LandingPage;
import PageObjects.driverInitialization;
import Util.OptionsClass;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.FileNotFoundException;

public class LandingPageStepDefintion {
//public WebDriver driver;
//public String actual;
OptionsClass optionsClass;

    public LandingPageStepDefintion(OptionsClass optionsClass){
        this.optionsClass=optionsClass;
    }

    @Given("User is on landing page")
    public void landingPage() throws FileNotFoundException {
        driverInitialization Driver=new driverInitialization(optionsClass);
        Driver.initDriver();
    }
    @When("User enters shortname {string} in search box and extract the name")
    public void searchProductName(String product){

        LandingPage lp=new LandingPage(optionsClass);
        lp.searchItem(product);
        //optionsClass.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(product);
        optionsClass.actual =  lp.productName().split("-")[0].trim();
    }

}
