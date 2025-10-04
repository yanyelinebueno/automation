package com.company.automation.tasks;

import com.company.automation.ui.UtestHomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import net.serenitybdd.screenplay.conditions.Check;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class StartRegistration implements Task {

    public static StartRegistration byClickingJoinNow() {
        return Tasks.instrumented(StartRegistration.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Check.whether(UtestHomePage.JOIN_NOW_HEADER_BUTTON.resolveFor(actor).isVisible())
                        .andIfSo(WaitUntil.the(UtestHomePage.JOIN_NOW_HEADER_BUTTON, isClickable())
                                .forNoMoreThan(15).seconds(),
                                Click.on(UtestHomePage.JOIN_NOW_HEADER_BUTTON))
                        .otherwise(
                                WaitUntil.the(UtestHomePage.JOIN_TODAY_CTA, isClickable())
                                        .forNoMoreThan(15).seconds(),
                                Click.on(UtestHomePage.JOIN_TODAY_CTA))
        );
    }
}
