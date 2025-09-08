package tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class OpenUrlTask implements Task {

    private final String url;

    public OpenUrlTask(String url) {
        this.url = url;
    }

    @Step("El usuario abre la URL: {0}")
    public static OpenUrlTask on(String url) {
        return instrumented(OpenUrlTask.class, url);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Open.url(url));
    }
}
