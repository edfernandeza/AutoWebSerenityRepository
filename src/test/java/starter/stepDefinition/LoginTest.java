package starter.stepDefinition;

import io.cucumber.java.en.Given;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import io.cucumber.java.Before;
import org.openqa.selenium.WebDriver;
import tasks.OpenUrlTask;

public class LoginTest extends PageObject {

    @Managed
    WebDriver driver;

    private Actor user;

    @Before
    public void actorSetup() {
        // 🔧 Inicializa el "Stage"
        OnStage.setTheStage(new OnlineCast());

        // 🎭 Crea el actor y le da la habilidad de navegar con el driver
        user = OnStage.theActorCalled("MedVida User");
        user.can(BrowseTheWeb.with(driver));
    }

    @Given("Usuario realiza el login del aplicativo")
    public void loginOrangeHRM() {
        user.attemptsTo(
                OpenUrlTask.on("https://www.facebook.com/")
        );
    }
}
