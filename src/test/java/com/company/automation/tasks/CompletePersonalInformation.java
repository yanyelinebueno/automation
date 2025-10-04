package com.company.automation.tasks;

import com.company.automation.models.UtestUser;
import com.company.automation.ui.UtestRegistrationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompletePersonalInformation implements Task {

    private final UtestUser user;

    public CompletePersonalInformation(UtestUser user) {
        this.user = user;
    }

    public static CompletePersonalInformation with(UtestUser user) {
        return Tasks.instrumented(CompletePersonalInformation.class, user);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(UtestRegistrationPage.FIRST_NAME, isVisible()).forNoMoreThan(30).seconds(),
                Enter.theValue(user.getFirstName()).into(UtestRegistrationPage.FIRST_NAME),
                Enter.theValue(user.getLastName()).into(UtestRegistrationPage.LAST_NAME),
                Enter.theValue(user.getEmail()).into(UtestRegistrationPage.EMAIL),
                SelectFromOptions.byVisibleText(user.getBirthMonth()).from(UtestRegistrationPage.BIRTH_MONTH),
                SelectFromOptions.byVisibleText(user.getBirthDay()).from(UtestRegistrationPage.BIRTH_DAY),
                SelectFromOptions.byVisibleText(user.getBirthYear()).from(UtestRegistrationPage.BIRTH_YEAR),
                WaitUntil.the(UtestRegistrationPage.PERSONAL_NEXT_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
                Click.on(UtestRegistrationPage.PERSONAL_NEXT_BUTTON)
        );
    }
}
