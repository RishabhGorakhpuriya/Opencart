package testCases;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

    @Test(dataProvider ="LoginData", dataProviderClass = DataProviders.class, groups = "DataDriven")
    public void verify_LoginDDT(String email, String password, String expResult){

        logger.info("******* Starting TC003_LoginDDT *******");
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLoginLnk();

            // login
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(email);
            lp.setPassword(password);
            lp.clickToLogin();

            MyAccountPage myAcc = new MyAccountPage(driver);
            boolean targetPage = myAcc.isMyAccountPageExist();

            if (expResult.equalsIgnoreCase("pass")) {
                if (targetPage == true) {
                    myAcc.clickToLogout();
                    Assert.assertTrue(true);

                } else {
                    Assert.assertTrue(false);
                }
            }
            if (expResult.equalsIgnoreCase("fail")) {
                if (targetPage == true) {
                    myAcc.clickToLogout();
                    Assert.assertTrue(false);
                } else {
                    Assert.assertTrue(true);
                }
            }
        }catch (Exception e){
            Assert.fail();
        }
        logger.info("******* Finished TC003_LoginDDT *********");
    }
}
