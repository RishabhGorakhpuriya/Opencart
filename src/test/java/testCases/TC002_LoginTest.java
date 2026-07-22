package testCases;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
    @Test(groups = {"Sanity", "Master"})
    public void verify_login(){
        logger.info("***** Starting TC002_LoginTest *****");
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLoginLnk();

            LoginPage lp = new LoginPage(driver);
            lp.setEmail("demo8080@gmail.com");
            lp.setPassword("asdfasdf12");
            lp.clickToLogin();

            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetPage = macc.isMyAccountPageExist();
            Assert.assertTrue(targetPage);
        }catch (Exception e){
            Assert.fail();
        }
        logger.info("***** finished  TC002_LoginTest *****");
    }
}
