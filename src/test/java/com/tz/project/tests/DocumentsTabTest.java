package com.tz.project.tests;

import core.desktop.BaseTest;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import pages.desktop.DocumentsPage;
import pages.desktop.HomePage;
import pages.desktop.LoginPage;
import utils.ConfigReader;

import java.awt.*;

public class DocumentsTabTest extends BaseTest {


    private LoginPage loginPage;
    private HomePage homePage;
    private DocumentsPage documentsPage;

    @BeforeClass
    public void setUpPagesAndLogin() throws InterruptedException {
        loginPage = new LoginPage(driver);
        homePage = new HomePage(driver);
        documentsPage = new DocumentsPage(driver);
        loginPage.login(ConfigReader.get("username"), ConfigReader.get("password"));
        homePage.selectProject(ConfigReader.get("projectName"));
    }

    @Test(priority = 1)
    public void createAndDeleteFolder() throws InterruptedException {
        homePage.navigateToModule(ConfigReader.get("module_documents"));
        documentsPage.createAndDeleteFolder(ConfigReader.get("folderName"));
    }

    @AfterClass
    public void logout() throws InterruptedException {
        loginPage.logout();
    }
}
