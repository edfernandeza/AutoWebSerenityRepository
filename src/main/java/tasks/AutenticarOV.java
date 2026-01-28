package tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Enter;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static page.LoginPage.*;

public class AutenticarOV implements Task {

    private final String email;

    public AutenticarOV(String email) {
        this.email = email;
    }

    public static AutenticarOV cloud(String email){
        return instrumented(AutenticarOV.class, email);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.attemptsTo(
                Enter.keyValues(email).into(CORREO)
        );

    }

}
