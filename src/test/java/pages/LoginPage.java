package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class LoginPage {
    //create constructor
    public LoginPage(){
        PageFactory.initElements(Driver.getDriver(),this);
    }

    @FindBy(id="signup")
    public  WebElement signUp;

    @FindBy(id="firstName")
    public WebElement firstName;

    @FindBy(id="lastName")
    public WebElement lastName;

    @FindBy(id="email")
    public WebElement email;

    @FindBy(id="password")
    public WebElement pass;

    @FindBy(id="submit")
    public WebElement submit;

    @FindBy(id="logout")
    public WebElement logOut;



    public void SignUp(String fname, String lname, String mail, String password){
        signUp.click();
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        email.sendKeys(mail);
        pass.sendKeys(password);
        submit.click();
    }
    public void logIn(String mail, String password){
        email.sendKeys(mail);
        pass.sendKeys(password);
        submit.click();
    }
    public void LogOutClick(){
        logOut.click();
    }

}