package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UpdateContactInfoPage {

    WebDriver driver;
    public UpdateContactInfoPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(name = "customer.firstName")
    public WebElement customerFirstName;

    @FindBy (name = "customer.lastName")
    WebElement customerLastName;

    @FindBy (id = "customer.address.street")
    WebElement streetaddress;

    @FindBy (name = "customer.address.city")
    WebElement city;

    @FindBy (name = "customer.address.state")
    WebElement state;

    @FindBy (name = "customer.address.zipCode")
    WebElement zipcode;

    @FindBy (name = "customer.phoneNumber")
    WebElement phoneNo;

    @FindBy (xpath = "//input[@value='Update Profile']")
    WebElement UpdateButton;


    public void enterFirstName(String firstName)
    {
        customerFirstName.clear();
        customerFirstName.sendKeys(firstName);
    }

    public void enterLastName( String lastName)
    {
        customerLastName.clear();
        customerLastName.sendKeys(lastName);
    }

    public void enterAddress(String address)
    {
        streetaddress.clear();
        streetaddress.sendKeys(address);
    }

    public void enterCity(String cityName)
    {
        city.clear();
        city.sendKeys(cityName);
    }

    public void enterState(String stateName)
    {
        state.clear();
        state.sendKeys(stateName);
    }

     public void enterZipcode(String zip)
     {
         zipcode.clear();
         zipcode.sendKeys(zip);
     }

     public void enterPhoneNo(String phoneNumber)
     {
         phoneNo.clear();
         phoneNo.sendKeys(phoneNumber);
     }

     public void clickOnUpdateButton()
     {
         UpdateButton.click();
     }

}
