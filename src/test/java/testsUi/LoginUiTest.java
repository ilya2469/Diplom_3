package testsUi;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import io.restassured.response.Response;
import models.UserModel;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import steps.UserStep;

import static data.TestData.EMAIL;
import static data.TestData.PASSWORD;
import static javax.swing.Action.NAME;
import static org.junit.Assert.assertTrue;

public class LoginUiTest extends BaseUiTest{
    private String userAccessToken;
    private UserModel user;

    @Before
    public void createUser() {
        user = new UserModel(EMAIL, PASSWORD, NAME);
        Response createResponse = UserStep.createUser(user);
        userAccessToken = UserStep.getUserAccessToken(createResponse);
    }

    @Test
    @DisplayName("Вход по кнопке 'Войти в аккаунт' на главной")
    @Description("Проверяет вход через кнопку на главной странице")
    public void testLoginFromMainButton() {
        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.waitForPageLoad();

        loginPage.login(EMAIL, PASSWORD);

        mainPage.clickPersonalAccountButton();
        assertTrue("Вход не удался: текст 'Профиль' не отображается",
                mainPage.isPersonalCabinetLoaded());
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    @Description("Проверяет вход через личный кабинет")
    public void testLoginFromPersonalCabinet() {
        mainPage.open();
        mainPage.clickPersonalAccountButton();
        loginPage.waitForPageLoad();

        loginPage.login(EMAIL, PASSWORD);

        mainPage.clickPersonalAccountButton();
        assertTrue("Вход не удался: текст 'Профиль' не отображается",
                mainPage.isPersonalCabinetLoaded());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверяет вход через ссылку в форме регистрации")
    public void testLoginFromRegisterForm() {
        mainPage.open();
        mainPage.clickPersonalAccountButton();   // открыли страницу логина
        loginPage.waitForPageLoad();

        loginPage.clickRegisterLink();           // перешли на регистрацию
        registerPage.waitForPageLoad();

        registerPage.clickLoginLink();           // вернулись на страницу логина
        loginPage.waitForPageLoad();

        loginPage.login(EMAIL, PASSWORD);

        mainPage.clickPersonalAccountButton();
        assertTrue("Вход не удался: текст 'Профиль' не отображается",
                mainPage.isPersonalCabinetLoaded());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверяет вход через форму восстановления пароля")
    public void testLoginFromPasswordRecovery() {
        mainPage.open();
        mainPage.clickLoginButton();
        loginPage.waitForPageLoad();

        loginPage.clickForgotPasswordLink();   // перешли на восстановление пароля
        registerPage.clickLoginLink();         // вернулись на страницу логина
        loginPage.waitForPageLoad();

        loginPage.login(EMAIL, PASSWORD);

        mainPage.clickPersonalAccountButton();
        assertTrue("Вход не удался: текст 'Профиль' не отображается",
                mainPage.isPersonalCabinetLoaded());
    }

    @After
    public void tearDownLoginUser() {
        if (userAccessToken != null) {
            UserStep.deleteUser(userAccessToken);
            userAccessToken = null;
        }
        if (driver != null) {
            driver.quit();
        }
    }
}
