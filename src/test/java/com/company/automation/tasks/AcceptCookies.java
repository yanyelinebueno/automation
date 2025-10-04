package com.company.automation.tasks;

import com.company.automation.ui.UtestHomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

public class AcceptCookies implements Task {

    public static AcceptCookies ifPresent() {
        return Tasks.instrumented(AcceptCookies.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        if (UtestHomePage.ACCEPT_COOKIES.resolveAllFor(actor).stream().anyMatch(element -> element.isDisplayed() && element.isEnabled())) {
            actor.attemptsTo(Click.on(UtestHomePage.ACCEPT_COOKIES));
        }
    }
}
