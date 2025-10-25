package com.demoqa.tests;

import com.demoqa.pages.HomePage;
import com.demoqa.pages.SidePanel;
import com.demoqa.pages.bookStore.LoginPage;
import com.demoqa.pages.bookStore.ProfilePage;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.HashMap;

public class LoginTest extends TestBase{

    @BeforeMethod
    public void precondition(){
        new HomePage(driver).getBookStore();
        new SidePanel(driver).selectLogin();
    }
    @Test
    public void loginPositiveTest(){
        new LoginPage(driver).enterUserData("Kris","Kk123456!").clickOnLoginButton();
        new ProfilePage(driver).verifyUserName("Kris");
    }
}
