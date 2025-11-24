package co.com.autoex.QA.tasks;

import co.com.autoex.QA.userinterfaces.PaymentPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Enter.theValue;
import static net.serenitybdd.screenplay.actions.Enter.keyValues;

public class FillPaymentInformation implements Task {

    private final Map<String, String> data;

    public FillPaymentInformation(Map<String, String> data) {
        this.data = data;
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                theValue(data.get("name_on_card")).into(PaymentPage.NAME_ON_CARD),
                theValue(data.get("card_number")).into(PaymentPage.CARD_NUMBER),
                theValue(data.get("cvc")).into(PaymentPage.CVC),
                theValue(data.get("expiration_month")).into(PaymentPage.EXPIRATION_MONTH),
                theValue(data.get("expiration_year")).into(PaymentPage.EXPIRATION_YEAR)
        );
    }

    public static FillPaymentInformation withData(Map<String, String> data) {
        return instrumented(FillPaymentInformation.class, data);
    }
}
