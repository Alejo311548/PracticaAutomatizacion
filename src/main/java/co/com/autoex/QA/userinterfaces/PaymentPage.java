package co.com.autoex.QA.userinterfaces;

import net.serenitybdd.core.annotations.findby.By;
import net.serenitybdd.screenplay.targets.Target;

public class PaymentPage {

    public static final Target NAME_ON_CARD = Target.the("Name on Card field")
            .locatedBy("//input[@name='name_on_card']");

    public static final Target CARD_NUMBER = Target.the("Card Number field")
            .locatedBy("//input[@name='card_number']");

    public static final Target CVC = Target.the("CVC field")
            .locatedBy("//input[@name='cvc']");

    public static final Target EXPIRATION_MONTH = Target.the("Expiration month field")
            .locatedBy("//input[@name='expiry_month']");

    public static final Target EXPIRATION_YEAR = Target.the("Expiration year field")
            .locatedBy("//input[@name='expiry_year']");

    public static final Target PAY_AND_CONFIRM_BUTTON = Target.the("Pay and Confirm Order button")
            .locatedBy("//button[@id='submit']");

    public static final Target DOWNLOAD_INVOICE_BUTTON = Target.the("Download Invoice button")
            .locatedBy("//a[contains(text(),'Download Invoice')]");

    public static final Target ORDER_CONFIRMATION_MESSAGE = Target.the("order confirmation message")
            .located(By.xpath("//p[contains(text(),'Congratulations') or contains(text(),'Your order has been placed')]"));

}
