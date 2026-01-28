package stepDefinition;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

import tasks.*;

public class LoginTest extends PageObject {

    @Managed
    WebDriver driver;

    private Actor user;

    @Before
    public void actorSetup() {
        OnStage.setTheStage(new OnlineCast());
        user = OnStage.theActorCalled("Actor");
        user.can(BrowseTheWeb.with(driver));
    }

    

    @Given("el usuario navega a la pagina OV")
    public void pageOV() {
        theActorInTheSpotlight().wasAbleTo(
                LoginOV.cloud()
        );
    }

    @When("el usuario ingresa las credenciales para autenticacion {string}")
    public void ingresaUsuario(String email) {
        theActorInTheSpotlight().wasAbleTo(
                AutenticarOV.cloud(email)
        );
    }

}
