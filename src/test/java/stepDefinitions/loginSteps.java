package stepDefinitions;

import io.cucumber.java.en.*;
import static org.junit.Assert.*;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.LoginPage;
import pages.SecurePage;

public class loginSteps {

    WebDriver driver;
    LoginPage loginPage;
    SecurePage securePage;

    @Given("User berada di halaman login")
    public void user_berada_di_halaman_login() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/login");
        loginPage = new LoginPage(driver);
    }

    @When("User mengisi username dengan {string}")
    public void user_mengisi_username_dengan(String username) {
        loginPage.enterUsername(username);
    }

    @When("User mengisi password dengan {string}")
    public void user_mengisi_password_dengan(String password) {
        loginPage.enterPassword(password);
    }

    @When("User menekan tombol login")
    public void user_menekan_tombol_login() {
        loginPage.clickLogin();
    }

    @Then("User diarahkan ke halaman {string}")
    public void user_diarahkan_ke_halaman(String url) {
        assertTrue(driver.getCurrentUrl().contains(url));
        securePage = new SecurePage(driver);
    }

    @Then("User melihat pesan {string}")
    public void user_melihat_pesan(String message) {
        assertTrue(loginPage.getAlertMessage().contains(message));
        driver.quit();
    }

    @Given("User sudah login dan berada di halaman {string}")
    public void user_sudah_login_dan_berada_di_halaman(String url) {
        loginPage = new LoginPage(driver);
        loginPage.enterUsername("tomsmith");
        loginPage.enterPassword("SuperSecretPassword!");
        loginPage.clickLogin();
        assertTrue(driver.getCurrentUrl().contains(url));
        securePage = new SecurePage(driver);
    }

    @When("User menekan tombol logout")
    public void user_menekan_tombol_logout() {
        securePage.clickLogout();
    }
}