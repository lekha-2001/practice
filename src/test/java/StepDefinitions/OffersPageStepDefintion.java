package StepDefinitions;

import PageObjects.OffersPage;
import PageObjects.driverInitialization;
import Util.OptionsClass;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.testng.Assert;

import java.util.Iterator;
import java.util.Set;

public class OffersPageStepDefintion {
    public String expected;
    public String childWindow;
    OptionsClass optionsClass;
   public OffersPageStepDefintion(OptionsClass optionsClass){
       this.optionsClass=optionsClass;
   }
    @Then("User search with shortname {string} in deals page and extract the name")
        public void dealsPage(String product){

        optionsClass.driver.findElement(By.linkText("Top Deals")).click();
        windowSwitching();
        optionsClass.driver.switchTo().window(childWindow);
        OffersPage offersPage = new OffersPage(optionsClass);
        offersPage.searchItem(product);
        //optionsClass.driver.findElement(By.xpath("//input[@type='search']")).sendKeys(product);

        expected = offersPage.productName1();

        }

        public void windowSwitching(){


            Set<String> wIds=optionsClass.driver.getWindowHandles();
            Iterator<String> its=wIds.iterator();
            String parentWindow=its.next();
            childWindow=its.next();
        }
        @Then("Validate both the extracted names of the product")
        public void Validation(){
            Assert.assertEquals(expected, optionsClass.actual);
        }
    }


