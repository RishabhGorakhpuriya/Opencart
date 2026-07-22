package testCases;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pageObject.AccountRegistrationPage;
import pageObject.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

    @Test(groups = {"Regression", "Master"})
    public void verify_account_registration(){
        try {
            logger.info("************ Starting TC0001_AccountRegistrationTest **************");
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            logger.info("************ Click on MyAccount Link **************");
            hp.clickRegisterLnk();
            logger.info("************ Click on Registration Link **************");

            AccountRegistrationPage regpage = new AccountRegistrationPage(driver);

            logger.info("************ Providing personal details **************");
            ;
            regpage.setFirstName(randomString().toUpperCase());
            regpage.setLastName(randomString().toUpperCase());
            regpage.setEmail(randomString() + "@gmail.com");
            regpage.setPhone(randomNumber());

            String password = randomAlphanumeric();

            regpage.setPassword(password);
            regpage.setCnfPassword(password);
            regpage.clickChkPolicy();
            regpage.clickSubmitBtn();

            logger.info("************ Validate expected message **************");
            String confirmMsg = regpage.getConfirmationMsg();
            if(confirmMsg.equals("Your Account Has Been Created!")){
                Assert.assertTrue(true);
            }else{
                logger.error("Test failed");
                logger.debug("Debug logs..");
                Assert.assertTrue(false);
            }
        }catch (Exception e){
            Assert.fail();
        }
        logger.info("****** Finished TC0001_AccountRegistrationTest *******");
    }
}
