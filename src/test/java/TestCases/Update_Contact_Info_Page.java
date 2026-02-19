package TestCases;

import PageObjectModel.HomePage;
import PageObjectModel.UpdateContactInfoPage;
import Utilities.BaseClass;
import org.testng.annotations.Test;

public class Update_Contact_Info_Page extends BaseClass {


    @Test
    public void fill_details_in_Contact_Info_Page()
    {
        //Home page data elements actions
        HomePage homePage=new HomePage(driver);
        homePage.clickonUpdateContactInfo();

        //Update Contact Info Page data elements actions
        UpdateContactInfoPage ContactInfoPage=new UpdateContactInfoPage(driver);
        ContactInfoPage.enterFirstName("Mukesh");
        ContactInfoPage.enterLastName("balan");
        ContactInfoPage.enterAddress("1431 Main St");
        ContactInfoPage.enterCity("Chennai");
        ContactInfoPage.enterState("Tamil Nadu");
        ContactInfoPage.enterZipcode("600001");
        ContactInfoPage.enterPhoneNo("9876543210");
        ContactInfoPage.clickOnUpdateButton();

    }
}