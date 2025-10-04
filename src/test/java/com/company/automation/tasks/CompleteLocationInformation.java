package com.company.automation.tasks;

import com.company.automation.models.UtestUser;
import com.company.automation.ui.UtestRegistrationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompleteLocationInformation implements Task {

    private final UtestUser user;

    public CompleteLocationInformation(UtestUser user) {
        this.user = user;
    }

    public static CompleteLocationInformation with(UtestUser user) {
        return Tasks.instrumented(CompleteLocationInformation.class, user);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(UtestRegistrationPage.CITY_AUTODETECTED, isVisible()).forNoMoreThan(30).seconds(),
                WaitUntil.the(UtestRegistrationPage.ZIP_AUTODETECTED, isVisible()).forNoMoreThan(30).seconds(),
                WaitUntil.the(UtestRegistrationPage.COUNTRY_AUTODETECTED, isVisible()).forNoMoreThan(30).seconds(),
                WaitUntil.the(UtestRegistrationPage.ADDRESS_NEXT_BUTTON, isClickable()).forNoMoreThan(15).seconds(),
                Click.on(UtestRegistrationPage.ADDRESS_NEXT_BUTTON)
        );
    }
}