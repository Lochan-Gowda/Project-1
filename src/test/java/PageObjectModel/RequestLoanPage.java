package PageObjectModel;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import java.util.List;

public class RequestLoanPage {

    WebDriver driver;

    public RequestLoanPage(WebDriver driver)
    {
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(id = "amount")
    WebElement loanAmount;

    @FindBy(id = "downPayment")
    WebElement downPayment;

    @FindBy(id= "fromAccountId")
    WebElement fromAccountId;

    @FindBy(xpath = "//input[@value='Apply Now']")
    WebElement applyButton;

    @FindBy(xpath = "//p[contains(text(),'Congratulations')]")
    WebElement successMessage;


    public void enterLoanAmount(String amount)
    {
        loanAmount.sendKeys(amount);
    }

    public void enterDownPayment(String Payment)
    {
        downPayment.sendKeys(Payment);
    }

    public void selectAccountType(Integer index)
    {
        Select select = new Select(fromAccountId);
        select.selectByIndex(index);
    }

    public void clickOnApplyButton() {
        applyButton.click();
    }

    public void successMessage(){
        String actualText = successMessage.getText();
        String expectedText = "Congratulations, your loan has been approved.";
        Assert.assertEquals(actualText, expectedText, "Success message does not match expected text.");

    }
}
