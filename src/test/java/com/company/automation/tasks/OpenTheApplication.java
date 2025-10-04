package com.company.automation.tasks;

import com.company.automation.ui.UtestHomePage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class OpenTheApplication implements Task {

    public static OpenTheApplication onTheUtestHomePage() {
        return Tasks.instrumented(OpenTheApplication.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(UtestHomePage.HOME_PAGE_URL));
    }
}