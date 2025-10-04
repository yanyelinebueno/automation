package com.company.automation.questions;

import com.company.automation.ui.UtestRegistrationPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class RegistrationConfirmation implements Question<String> {

    public static RegistrationConfirmation message() {
        return new RegistrationConfirmation();
    }

    @Override
    public String answeredBy(Actor actor) {
        return Text.of(UtestRegistrationPage.CONFIRMATION_MESSAGE)
                .answeredBy(actor)
                .trim();
    }
}