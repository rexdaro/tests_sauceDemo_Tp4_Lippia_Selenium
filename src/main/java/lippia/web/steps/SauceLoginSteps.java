package lippia.web.steps;
import com.crowdar.core.PageSteps;
import cucumber.api.PendingException;
import gherkin.ast.ScenarioOutline;
import io.cucumber.java.en.*;
import lippia.web.services.SauceAuthService;

public class SauceLoginSteps extends PageSteps {

    @Given("^El cliente esta en la pagina login de sauce$")
    public void home() {
        SauceAuthService.navegarWeb();
    }

    @When("Ingreso con el usuario {string} y el password {string}")
    public void ingresoConElUsuarioYElPassword(String user, String password) {
        SauceAuthService.enterUserCriteria(user);
        SauceAuthService.enterPasswordCriteria(password);
    }

    @When("Realizo click en el boton login")
    public void realizoClickEnElBotonLogin() {
        SauceAuthService.clickLoginButton();
    }

    @Then("El cliente ve la pagina {string}")
    public void verifyPage(String pagina){
        SauceAuthService.verifyPage(pagina);
    }


}
    