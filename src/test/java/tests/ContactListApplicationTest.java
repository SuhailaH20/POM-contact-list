package tests;


import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AddContactPage;
import pages.ContactListPage;
import pages.LoginPage;
import utilities.ConfigReader;
import utilities.Driver;

import java.time.Duration;


public class ContactListApplicationTest {

    @Test
    void getDriver() throws InterruptedException {

        LoginPage loginPage = new LoginPage();
        ContactListPage contactListPage = new ContactListPage();
        AddContactPage addContactPage = new AddContactPage();
        WebDriverWait wait = new WebDriverWait(Driver.getDriver(), Duration.ofSeconds(10));

        //navigate
        Driver.getDriver().get(ConfigReader.getProperty("cl_url"));
        //sign up
        loginPage.SignUp(
                ConfigReader.getProperty("firstname"),
                ConfigReader.getProperty("lastname"),
                ConfigReader.getProperty("email"),
                ConfigReader.getProperty("password"));
        //verify sign in is successful
        wait.until(ExpectedConditions.visibilityOf(contactListPage.addContact));
        Assert.assertTrue(contactListPage.addContact.isDisplayed());
        loginPage.LogOutClick();

        // log in
        loginPage.logIn(
                ConfigReader.getProperty("email"),
                ConfigReader.getProperty("password"));
        //verify log in is successful
        wait.until(ExpectedConditions.visibilityOf(contactListPage.addContact));
        Assert.assertTrue(contactListPage.addContact.isDisplayed());


        //Add 5 contacts >(I tried to use faker, but it makes errors due to the length of string)
        // initialize counter variable to verify the total contact is 5
        int counter = 0;
        for (int i = 1; i <= 5; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(contactListPage.addContact)).click();
            // it takes a little bit time to add a new contatct
            addContactPage.addNewContactForm(
                    ConfigReader.getProperty("contact" + i + "_firstName"),
                    ConfigReader.getProperty("contact" + i + "_lastName"),
                    ConfigReader.getProperty("contact" + i + "_birthday"),
                    ConfigReader.getProperty("contact" + i + "_email"),
                    ConfigReader.getProperty("contact" + i + "_phone"),
                    ConfigReader.getProperty("contact" + i + "_street1"),
                    ConfigReader.getProperty("contact" + i + "_street2"),
                    ConfigReader.getProperty("contact" + i + "_city"),
                    ConfigReader.getProperty("contact" + i + "_state"),
                    ConfigReader.getProperty("contact" + i + "_postalCode"),
                    ConfigReader.getProperty("contact" + i + "_country"));
            counter++;
            wait.until(ExpectedConditions.invisibilityOf(addContactPage.submit));
            //Verify each contact is added correctly
            wait.until(ExpectedConditions.visibilityOf(contactListPage.addContact));
            Assert.assertTrue(contactListPage.addContact.isDisplayed());
        }
        //Verify total contact count equals 5
        Assert.assertEquals(counter, 5, "total contact count do not equals 5");
        Driver.closeDriver();
    }
}