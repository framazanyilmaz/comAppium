package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {

    LoginPage loginPage = new LoginPage(BaseTest.driver);

    @Given("user verify that app is opened")
    public void theUserOpenApp() {
        loginPage.appOpened();
    }

    @When("the user clicks on the ascending tab")
    public void theUserClicksAsc() {
       loginPage.clickAsc();
    }
    @When("the user clicsk on the price asc")
    public void theUserClicksPRiceAsc() {
        loginPage.priceAsc();
    }





}
