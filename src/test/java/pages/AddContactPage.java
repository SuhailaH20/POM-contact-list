package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utilities.Driver;

public class AddContactPage {
    public AddContactPage(){
        PageFactory.initElements(Driver.getDriver(),this);

    }

    @FindBy(id="add-contact")
    public WebElement addContact;

    @FindBy(id="firstName")
    public WebElement firstName;

    @FindBy(id="lastName")
    public WebElement lastName;

    @FindBy(id="birthdate")
    public WebElement birthdate;

    @FindBy(id="email")
    public WebElement email;

    @FindBy(id="phone")
    public WebElement phone;

    @FindBy(id="street1")
    public WebElement street1;

    @FindBy(id="street2")
    public WebElement street2;

    @FindBy(id="city")
    public WebElement city;

    @FindBy(id="stateProvince")
    public WebElement stateProvince;

    @FindBy(id="postalCode")
    public WebElement postalCode;

    @FindBy(id="country")
    public WebElement country;

    @FindBy(id="submit")
    public WebElement submit;


    public void addContactForm(String fname,String lname, String Brithdate, String mail, String phoneNum, String fstreet1, String Sstreet2, String cityName, String stateName, String postalCodeNum, String countryName){
        firstName.sendKeys(fname);
        lastName.sendKeys(lname);
        birthdate.sendKeys(Brithdate);
        email.sendKeys(mail);
        phone.sendKeys(phoneNum);
        street1.sendKeys(fstreet1);
        street2.sendKeys(Sstreet2);
        city.sendKeys(cityName);
        stateProvince.sendKeys(stateName);
        postalCode.sendKeys(postalCodeNum);
        country.sendKeys(countryName);

    }
    public void addNewContactForm(String fname,String lname, String Brithdate, String mail, String phoneNum, String fstreet1, String Sstreet2, String cityName, String stateName, String postalCodeNum, String countryName){
        addContact.click();
        addContactForm(fname,lname,Brithdate,mail,phoneNum,fstreet1,Sstreet2,cityName,  stateName, postalCodeNum, countryName);
        submitButton();
    }
    public void submitButton(){
        submit.click();
    }



}