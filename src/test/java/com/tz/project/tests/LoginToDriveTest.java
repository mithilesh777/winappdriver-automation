package com.tz.project.tests;

import core.desktop.BaseTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.desktop.HomePage;
import pages.desktop.LoginPage;
import utils.ConfigReader;


public class LoginToDriveTest extends BaseTest {

    private LoginPage loginPage;
    private HomePage homePage;


    @BeforeClass
    public void setUpPagesAndLogin() throws InterruptedException {
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
    }

    @Test(priority = 1)
    public void selectProjectAndGoToPhotos() throws InterruptedException {
        homePage.selectProject(ConfigReader.get("projectName"));
        homePage.navigateToModule(ConfigReader.get("module_photos"));
    }

    @Test(priority = 2)
    public void navigateToSchedule() throws InterruptedException {
        homePage.navigateToModule(ConfigReader.get("module_schedule"));
    }

    @Test(priority = 3)
    public void navigateToEmails() throws InterruptedException {
        homePage.navigateToModule(ConfigReader.get("module_emails"));
    }

    @Test(priority = 4)
    public void logout() throws InterruptedException {
        loginPage.logout();
    }
}
