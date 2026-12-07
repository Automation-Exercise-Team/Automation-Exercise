package stepdefinitions;

import base.BaseTest;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

    @Before
    public void setUp() {
        BaseTest.initDriver();
    }

    @After
    public void tearDown() {
        BaseTest.quitDriver();
    }
}