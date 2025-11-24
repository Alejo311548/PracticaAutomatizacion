package co.com.autoex.QA.stepdefinitions;

import co.com.autoex.QA.questions.ItemInShoppingCart;
import co.com.autoex.QA.questions.OrderConfirmationMessage;
import co.com.autoex.QA.tasks.*;
import co.com.autoex.QA.utils.WaitTime;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.Map;

import static co.com.autoex.QA.stepdefinitions.Hooks.user;
import static co.com.autoex.QA.userinterfaces.AddToCart.ADD_TO_CART;
import static co.com.autoex.QA.userinterfaces.ProductsPageUI.PRODUCTS;
import static co.com.autoex.QA.userinterfaces.SearchProductUI.BUTTON_SEARCH;
import static co.com.autoex.QA.userinterfaces.ViewCartUI.VIEW_CART;
import static co.com.autoex.QA.userinterfaces.ViewProductUI.VIEW_PRODUCT;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PurchaseStepDefinition {

    @When("the user presses the Proceed To Checkout button")
    public void theUserPressesProceedToCheckoutButton() {
        user.attemptsTo(ProceedToCheckout.press());
    }

    @When("the user presses the Place Order button")
    public void theUserPressesPlaceOrderButton() {
        user.attemptsTo(PlaceOrder.press());
    }

    @And("the user fills the payment information with:")
    public void the_user_fills_the_payment_information_with(Map<String, String> dataTable) {
        user.attemptsTo(
                FillPaymentInformation.withData(dataTable)
        );
    }

    @And("the user presses the Pay and Confirm Order button")
    public void the_user_presses_the_Pay_and_Confirm_Order_button() {
        user.attemptsTo(
                PayAndConfirmOrder.press()
        );
    }

    @And("the user presses the Download Invoice button")
    public void the_user_presses_the_Download_Invoice_button() {
        user.attemptsTo(
                DownloadInvoice.press()
        );
    }

    @Then("the user should complete the purchase and download the invoice successfully")
    public void theUserShouldCompleteThePurchaseAndDownloadTheInvoiceSuccessfully() {
        user.should(
                seeThat(OrderConfirmationMessage.isDisplayed())
        );
    }







}
