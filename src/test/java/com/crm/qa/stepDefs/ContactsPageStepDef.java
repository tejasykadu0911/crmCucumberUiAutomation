package com.crm.qa.stepDefs;

import com.crm.qa.modules.contacts.ContactsObject;
import com.crm.qa.testcases.ContactsPageTest;
import com.crm.qa.testcases.LoginPageTests;
import com.crm.qa.util.TestUtil;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.io.IOException;
import java.util.List;

public class ContactsPageStepDef {
    ContactsPageTest contactsPageTest = new ContactsPageTest();

    @Given("login to contacts page")
    public void login_to_contacts_page() {
        contactsPageTest.setUp();
    }
    @When("add contacts")
    public void add_contacts() throws IOException, InterruptedException {

        List<ContactsObject> contacts = TestUtil.createContactsListOfObjectss();
        for(ContactsObject contactsObject: contacts){
            contactsPageTest.createNewContact(contactsObject);
        }


    }
    @Then("close application")
    public void close_application() {
        contactsPageTest.tearDown();
    }



}
