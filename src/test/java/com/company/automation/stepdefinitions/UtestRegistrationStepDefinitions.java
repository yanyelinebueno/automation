package com.company.automation.stepdefinitions;

import com.company.automation.models.UtestUser;
import com.company.automation.questions.RegistrationConfirmation;
import com.company.automation.tasks.AcceptCookies;
import com.company.automation.tasks.CompleteDevicesInformation;
import com.company.automation.tasks.CompleteLocationInformation;
import com.company.automation.tasks.CompletePersonalInformation;
import com.company.automation.tasks.CompleteSecurityInformation;
import com.company.automation.tasks.OpenTheApplication;
import com.company.automation.tasks.StartRegistration;
import com.company.automation.ui.UtestRegistrationPage;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.GivenWhenThen;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static org.hamcrest.Matchers.containsString;

public class UtestRegistrationStepDefinitions {

    private UtestUser user;

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }

    @Given("que {string} desea unirse a la comunidad de uTest")
    public void actorDeseaUnirseALaComunidadDeUTest(String actorName) {
        user = UtestUser.random();

        OnStage.theActorCalled(actorName).wasAbleTo(
                OpenTheApplication.onTheUtestHomePage(),
                AcceptCookies.ifPresent(),
                StartRegistration.byClickingJoinNow()
        );
    }

    @When("completa el formulario de registro de uTest con datos validos")
    public void completaElFormularioDeRegistroDeUTestConDatosValidos() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                CompletePersonalInformation.with(user),
                CompleteLocationInformation.with(user),
                CompleteDevicesInformation.choosingAvailableOptions(),
                CompleteSecurityInformation.with(user)
        );
    }

    @Then("deberia ver el mensaje de confirmacion de registro")
    public void deberiaVerElMensajeDeConfirmacionDeRegistro() {
        OnStage.theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(UtestRegistrationPage.CONFIRMATION_MESSAGE, isVisible())
                        .forNoMoreThan(30).seconds()
        );

        OnStage.theActorInTheSpotlight().should(
                GivenWhenThen.seeThat(RegistrationConfirmation.message(),
                        containsString("We are excited that you have found your way to uTest"))
        );
    }
}