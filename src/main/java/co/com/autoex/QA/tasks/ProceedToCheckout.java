package co.com.autoex.QA.tasks;

import co.com.autoex.QA.userinterfaces.ViewCartUI;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;

public class ProceedToCheckout implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(ViewCartUI.PROCEED_TO_CHECKOUT_BUTTON)
        );
    }

    public static ProceedToCheckout press() {
        return instrumented(ProceedToCheckout.class);
    }
}
