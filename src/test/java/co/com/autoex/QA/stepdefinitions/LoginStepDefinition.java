package co.com.autoex.QA.stepdefinitions;

import co.com.autoex.QA.tasks.LoginTask;
import io.cucumber.java.en.Given;
import co.com.autoex.QA.stepdefinitions.Hooks;

public class LoginStepDefinition {

    @Given("that the user logs in with valid credentials")
    public void the_user_logs_in_with_valid_credentials() {
        Hooks.user.attemptsTo(
                LoginTask.withCredentials("alejo311548@gmail.com", "12345678")
        );
    }
}
