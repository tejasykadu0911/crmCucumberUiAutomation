package com.crm.qa.stepDefs;

import com.crm.qa.pages.LoginPage;
import com.crm.qa.testcases.LoginPageTests;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Stack;

public class LoginPageStepDef {
    LoginPageTests loginPageTests = new LoginPageTests();

    @Given("Login page url")
    public void login_page_url() {
        loginPageTests.setUp();

    }
    @When("Login into CRM application")
    public void login_into_crm_application() {

    }
    @Then("verify title of page")
    public void verify_title_of_page() {
        loginPageTests.loginPageTitleTest();
    }


    @And("exit the application")
    public void exitTheApplication() {
        loginPageTests.tearDown();
    }
}
