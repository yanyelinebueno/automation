package com.company.automation.tasks;

import com.company.automation.models.UtestUser;
import com.company.automation.ui.UtestRegistrationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.WebElement;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompleteSecurityInformation implements Task {

    private final UtestUser user;

    public CompleteSecurityInformation(UtestUser user) {
        this.user = user;
    }

    public static CompleteSecurityInformation with(UtestUser user) {
        return Tasks.instrumented(CompleteSecurityInformation.class, user);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(UtestRegistrationPage.PASSWORD, isVisible()).forNoMoreThan(20).seconds(),
                Enter.theValue(user.getPassword()).into(UtestRegistrationPage.PASSWORD),
                Enter.theValue(user.getPassword()).into(UtestRegistrationPage.CONFIRM_PASSWORD)
        );

        clickIfNotSelected(actor, UtestRegistrationPage.TERMS_CHECKBOX.resolveFor(actor));
        clickIfNotSelected(actor, UtestRegistrationPage.PRIVACY_CHECKBOX.resolveFor(actor));

        actor.attemptsTo(
                WaitUntil.the(UtestRegistrationPage.SIGN_UP_BUTTON, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(UtestRegistrationPage.SIGN_UP_BUTTON)
        );
    }

    private <T extends Actor> void clickIfNotSelected(T actor, WebElement checkbox) {
        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }
}
