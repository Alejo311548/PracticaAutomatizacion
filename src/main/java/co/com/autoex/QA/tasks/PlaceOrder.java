package co.com.autoex.QA.tasks;

import co.com.autoex.QA.userinterfaces.CheckoutPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;

public class PlaceOrder implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(CheckoutPage.PLACE_ORDER_BUTTON)

        );
    }

    public static PlaceOrder press() {
        return instrumented(PlaceOrder.class);
    }
}
