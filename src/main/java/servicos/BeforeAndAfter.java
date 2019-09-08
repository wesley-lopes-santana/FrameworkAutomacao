package servicos;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;
import utilidades.Utilidades;

public class BeforeAndAfter extends Driver {
//	private static String nomeDoCenario;
	@Before
	public static void inicializaBrowser() {
//		nomeDoCenario = scenario.getName().trim().replaceAll(" ", "");
		Driver.getInstance().get("http://www.juliodelima.com.br/taskit/");
		System.out.println("Início do teste");
	}
		
	@After
	public static void finalizarTeste(Scenario teste) {
		new Utilidades().screenshot(teste.getName());
		encerraDriver();
		System.out.println("Teste finalizado");
		
	}
}
