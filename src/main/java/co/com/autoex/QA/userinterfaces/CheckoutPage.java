package co.com.autoex.QA.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class CheckoutPage {

    public static final Target PLACE_ORDER_BUTTON = Target.the("Place Order button")
            .locatedBy("//a[contains(text(),'Place Order')]");
}
