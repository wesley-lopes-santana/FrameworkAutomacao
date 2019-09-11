package fazendo_Login_E_Criando_E_Visualizando_Task;

import org.junit.runner.RunWith;

import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;

@RunWith(Cucumber.class)
@CucumberOptions(features = "src/test/java/fazendo_Login_E_Criando_E_Visualizando_Task/FazendoLoginECriandoEVisualizandoTask.feature", glue = { "" }, plugin = {"pretty"}, 
monochrome = true, dryRun = false)
public class Runner {

}
