package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{
    public HomePage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "(//span[normalize-space()='My Account'])[1]") WebElement myAccount;

    @FindBy(xpath = "//a[normalize-space()='Register']") WebElement lnkRegister;

    @FindBy(xpath = "//a[normalize-space()='Login']") WebElement lnkLogin;

    public void clickMyAccount(){
        myAccount.click();
    }

    public void clickRegisterLnk(){
        lnkRegister.click();
    }

    public void clickLoginLnk(){
        lnkLogin.click();
    }
}
