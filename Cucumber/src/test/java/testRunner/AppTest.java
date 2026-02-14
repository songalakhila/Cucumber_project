package testRunner;
import org.junit.runner.RunWith;
import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(dryRun = true,
features = {"./Featurefiles/Supplier.feature"},tags ="@LoginTest,@Suppliers")
public class AppTest {

}
