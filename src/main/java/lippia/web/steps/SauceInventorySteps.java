package lippia.web.steps;

import com.crowdar.core.PageSteps;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import lippia.web.services.SauceAuthService;
import lippia.web.services.SauceInventoryService;


public class SauceInventorySteps extends PageSteps {


    @Given("El cliente ha iniciado sesion y agregado {string} productos al carrito")
    public void loginAndAddProducts(String cantidadProductos) {

        SauceAuthService.navegarWeb();
        SauceAuthService.enterUserCriteria("standard_user");
        SauceAuthService.enterPasswordCriteria("secret_sauce");
        SauceAuthService.clickLoginButton();


        SauceInventoryService.clickAddToCartButtonLabsBackpack();
        SauceInventoryService.clickAddToCartButtonLabsBikelight();


        SauceInventoryService.verifyAddToCart(cantidadProductos);
    }

    @Given("El contador de productos en el carrito tiene \"0\" productos")
    public void verify0ItemsInCart(){
        SauceInventoryService.verifyRemoveToCart();
    }

//    @Given("El carrito tiene el producto \"Sauce Labs Backpack\"")
//    public void verifyCartWhitSauceProduct(){
//        SauceInventoryService.clickAddToCartButton();
//    }

    @When("Realizo click en el boton \"Add to cart\" de Sauce Labs Backpack")
    public void clickButtonAddToCartSauceLabsBackpack() {
        SauceInventoryService.clickAddToCartButtonLabsBackpack();
    }

    @When("Realizo click en el boton \"Add to cart\" de Sauce Labs Bike Light")
    public void clickButtonAddToCartSauceLabsBikelight() {
        SauceInventoryService.clickAddToCartButtonLabsBikelight();
    }

    @Then("El contador de productos en el carrito tiene {string} productos")
    public void verifyAddToCart(String cantidad) {
        SauceInventoryService.verifyAddToCart(cantidad);
    }


    @When("El cliente hace click en el boton \"remove\" del producto \"Sauce Labs Backpack\"")
    public void clickRemoveToCart() {
        SauceInventoryService.clickRemoveToCart();
    }

    @When("El cliente hace click en el carrito")
    public void clickInCart() {
        SauceInventoryService.clickCart();
    }


    @When("El cliente hace click en el boton {string}")
    public void clickButtonTo(String boton) {

//        aqui habia echo la logica pero me dijeron que no se debe meter logica en los steps

//        switch (boton) {
//            case "checkout":
//                SauceInventoryService.clickInCheckout();
//                break;
//            case "continue":
//                SauceInventoryService.clickInContinue();
//                break;
//            case "finish":
//                SauceInventoryService.clickInFinish();
//                break;
//            default:
//                break;
//        }

        SauceInventoryService.clickInButton(boton);


    }

    @When("El cliente completa sus datos personales con Nombre {string}, Apellido {string} y Codigo Postal {string}")
    public void click1(String name, String lastName, String zipCode){
        SauceInventoryService.enterNameCriteria(name);
        SauceInventoryService.enterLastNameCriteria(lastName);
        SauceInventoryService.enterZipCodeCriteria(zipCode);
    }



    @Then("El cliente ve el mensaje {string}")
    public void verificarMensaje(String message){
        SauceInventoryService.verifyMessage(message);
    }


}
