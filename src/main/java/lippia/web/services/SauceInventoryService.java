package lippia.web.services;
import com.crowdar.core.actions.ActionManager;
import lippia.web.constants.SauceConstants;
import org.testng.Assert;

public class SauceInventoryService extends ActionManager {


    public static void clickAddToCartButtonLabsBackpack() {
        click(SauceConstants.ADD_TO_CART_BUTTON_SAUCE_LABS_BACKPACK);
    }
    public static void clickAddToCartButtonLabsBikelight() {
        click(SauceConstants.ADD_TO_CART_BUTTON_SAUCE_BIKE_LIGHT);
    }

    public static void verifyAddToCart(String cantidad){
        String cartContain = getText(SauceConstants.CART_CONTAIN);
        Assert.assertEquals(cartContain, cantidad, "no contiene la cantidad esperada de articulos el carrito");
    }

    public static void clickRemoveToCart(){
        click(SauceConstants.REMOVE_TO_CART_BUTTON_NAME);
    }

    public static void verifyRemoveToCart(){
        waitInvisibility(SauceConstants.CART_CONTAIN);
    }

    public static void clickCart() {
        click(SauceConstants.CART_BUTTON);
    }

    public static void clickInCheckout() {
        click(SauceConstants.CHECKOUT_BUTTON);
    }

    public static void clickInContinue() {
        click(SauceConstants.CONTINUE_BUTTON);
    }

    public static void clickInFinish() {
        click(SauceConstants.FINISH_BUTTON);
    }

    public static void verifyMessageCheckoutOverview(){
        String mensaje = getText(SauceConstants.MESSAGE_TITLE_CHECKOUT_OVERVIEW);
        Assert.assertEquals(mensaje, "Checkout: Overview", "no contiene el mensaje esperado");
    }


    public static void clickInButton(String button) {
        switch (button) {
            case "checkout":
                clickInCheckout();
                break;
            case "continue":
                clickInContinue();
                break;
            case "finish":
                verifyMessageCheckoutOverview();
                clickInFinish();
                break;
            default:
                break;
        }
    }

    public static void enterNameCriteria( String name ) {
        setInput(SauceConstants.INPUT_NAME_CHECKOUT_XPATH, name);
    }

    public static void enterLastNameCriteria( String lastName ) {
        setInput(SauceConstants.INPUT_LAST_NAME_CHECKOUT_XPATH, lastName);
    }

    public static void enterZipCodeCriteria( String zipCode ) {
        setInput(SauceConstants.INPUT_ZIPCODE_CHECKOUT_XPATH, zipCode);
    }

    public static void verifyMessage(String message){
        String mensaje = getText(SauceConstants.MESSAGE_ORDER_COMPLETED);
        Assert.assertEquals(mensaje, message, "no contiene el mensaje esperado");

    }




}
