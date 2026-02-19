package TestCases;

import PageObjectModel.HomePage;
import PageObjectModel.RequestLoanPage;
import Utilities.BaseClass;
import org.testng.annotations.Test;

public class Request_Loan extends BaseClass {


    @Test
    public void fill_details_in_Loan_screen()
    {
        //Home page data elements actions
        HomePage homePage=new HomePage(driver);
        homePage.clickonReuestLoan();

        //Reuest Loan Page data elements actions
        RequestLoanPage LoanPage=new RequestLoanPage(driver);
        LoanPage.enterLoanAmount("3456");
        LoanPage.enterDownPayment("500");
        LoanPage.selectAccountType(0);
        LoanPage.clickOnApplyButton();
        LoanPage.successMessage();

    }
}