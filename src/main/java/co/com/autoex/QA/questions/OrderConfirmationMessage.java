package co.com.autoex.QA.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.core.pages.WebElementFacade;
import static co.com.autoex.QA.userinterfaces.PaymentPage.ORDER_CONFIRMATION_MESSAGE;

public class OrderConfirmationMessage implements Question<Boolean> {

    @Override
    public Boolean answeredBy(Actor actor) {
        WebElementFacade message = ORDER_CONFIRMATION_MESSAGE.resolveFor(actor);
        return message.isVisible();
    }

    public static OrderConfirmationMessage isDisplayed() {
        return new OrderConfirmationMessage();
    }
}
