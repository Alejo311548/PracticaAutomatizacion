package co.com.autoex.QA.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {

    public static final Target LOGIN_LINK = Target.the("Login link")
            .located(By.xpath("//a[contains(text(),'Signup / Login')]"));

    public static final Target EMAIL_FIELD = Target.the("Email input field")
            .located(By.xpath("//input[@data-qa='login-email']"));

    public static final Target PASSWORD_FIELD = Target.the("Password input field")
            .located(By.xpath("//input[@data-qa='login-password']"));

    public static final Target LOGIN_BUTTON = Target.the("Login button")
            .located(By.xpath("//button[@data-qa='login-button']"));
}
