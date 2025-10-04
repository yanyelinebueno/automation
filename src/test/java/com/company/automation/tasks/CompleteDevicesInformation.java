package com.company.automation.tasks;

import com.company.automation.interactions.SelectFirstAvailableOption;
import com.company.automation.ui.UtestRegistrationPage;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.util.List;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class CompleteDevicesInformation implements Task {

    public static CompleteDevicesInformation choosingAvailableOptions() {
        return Tasks.instrumented(CompleteDevicesInformation.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        optionallySelect(actor, UtestRegistrationPage.COMPUTER_OS);
        optionallySelect(actor, UtestRegistrationPage.COMPUTER_OS_VERSION);
        optionallySelect(actor, UtestRegistrationPage.COMPUTER_LANGUAGE);
        optionallySelect(actor, UtestRegistrationPage.MOBILE_BRAND);
        optionallySelect(actor, UtestRegistrationPage.MOBILE_MODEL);
        optionallySelect(actor, UtestRegistrationPage.MOBILE_OS);

        actor.attemptsTo(
                WaitUntil.the(UtestRegistrationPage.DEVICES_NEXT_BUTTON, isClickable()).forNoMoreThan(20).seconds(),
                Click.on(UtestRegistrationPage.DEVICES_NEXT_BUTTON)
        );
    }

    private <T extends Actor> void optionallySelect(T actor, Target dropdown) {
        List<WebElementFacade> elements = dropdown.resolveAllFor(actor);
        if (elements.isEmpty()) {
            return;
        }

        WebElementFacade element = elements.get(0);
        if (!element.isVisible()) {
            actor.attemptsTo(WaitUntil.the(dropdown, isVisible()).forNoMoreThan(10).seconds());
            element = dropdown.resolveFor(actor);
        }

        if (!element.isEnabled()) {
            return;
        }

        actor.attemptsTo(SelectFirstAvailableOption.from(dropdown));
    }
}