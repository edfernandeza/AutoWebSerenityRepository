package page;


import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {
    public static final Target USER = Target.the("Usuario Box").located(By.name("username"));
    public static final Target PASSWORD = Target.the("Password Box").located(By.name("password"));
    public static final Target CORREO = Target.the("Correo Box").located(By.xpath("//*[@id=\"personEmail\"]"));
}
