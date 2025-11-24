package co.com.autoex.QA.tasks;

import co.com.autoex.QA.userinterfaces.PaymentPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.actions.Click.on;

public class DownloadInvoice implements Task {

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                on(PaymentPage.DOWNLOAD_INVOICE_BUTTON)
        );
    }

    public static DownloadInvoice press() {
        return instrumented(DownloadInvoice.class);
    }
}
