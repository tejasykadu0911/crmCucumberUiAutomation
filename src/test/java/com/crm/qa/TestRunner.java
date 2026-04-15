package com.crm.qa;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/java/resources/Features",glue = {"com/crm/qa/stepDefs"})
//@ConfigurationParameter(key = "cucumber.execution.parallel.enabled", value = "true")
public class TestRunner {
}
