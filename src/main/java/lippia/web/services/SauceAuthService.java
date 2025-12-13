package lippia.web.services;
import com.crowdar.core.PropertyManager;
import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.SauceConstants;
import org.testng.Assert;

import static com.crowdar.core.actions.WebActionManager.navigateTo;

public class SauceAuthService extends ActionManager {

    public static void navegarWeb(){
        navigateTo(PropertyManager.getProperty("web.base.url"));
    }

    public static void enterUserCriteria(String text) {
        setInput(SauceConstants.INPUT_USER_LOGIN_XPATH, text);
    }

    public static void enterPasswordCriteria(String text) {
        setInput(SauceConstants.INPUT_PASSWORD_LOGIN_XPATH, text);
    }

    public static void clickLoginButton() {
        click(SauceConstants.LOGIN_BUTTON_NAME);
    }

    public static void verifyPage(String pagina) {
        if (pagina.equals("productos")) {

            String title = getText(SauceConstants.PRODUCTS_TITLE_CLASS);
            Assert.assertEquals(title, "Products", "Error: No se encontró el título de Productos.");

        } else if (pagina.equals("lockedOut")) {
            String expectedError = "Epic sadface: Sorry, this user has been locked out.";
            String actualError = getText(SauceConstants.ERROR_MESSAGE);
            Assert.assertEquals(actualError, expectedError,
                    "El mensaje de error no se mostró o el texto no coincide.");
        }
        else if (pagina.equals("error")) {
            String expectedError = "Epic sadface: Username and password do not match any user in this service";
            String actualError = getText(SauceConstants.ERROR_MESSAGE);
            Assert.assertEquals(actualError, expectedError,
                    "El mensaje de error no se mostró o el texto no coincide.");
        }
    }

}
