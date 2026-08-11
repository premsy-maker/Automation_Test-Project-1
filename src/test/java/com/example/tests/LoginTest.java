package com.example.tests;
import com.example.pages.LoginPage;
import com.example.utils.TextFileUtils;
//import com.example.utils.TextFileUtils;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @DataProvider(name = "textLoginData")
    public Object[][] getLoginDataFromText() {
        // macOS path relative to project root
        String filePath = "src/test/resources/testdata/LoginData.txt";
        return TextFileUtils.getTextData(filePath);
    }
    @Test(dataProvider = "textLoginData")
    public void testLoginWithTextData(String username, String password) {
        LoginPage loginPage = new LoginPage(getPage());
        loginPage.navigateTo();
        
        loginPage.login(username, password);

        String message = loginPage.getFlashMessageText();
        Assert.assertTrue(message.contains("Your username is invalid!") || message.contains("You logged into a secure area!"));
    }
    

}
