package fazendo_Login_E_Criando_E_Visualizando_Task;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.By;

import utilidades.Utilidades;

public class TaskPageObject extends Utilidades {
	
	private By btnSignUpNow = By.id("signup");
	private By cmpNome = By.name("name");
	private By cmpLogin = By.name("login");
	private By cmpPassword = By.name("password");
	private By btnSaveCadastro = By.xpath("//*[@class='modal-action waves-effect waves-green btn-flat']");
	private By btnAdicionarNovaTarefa = By.xpath("//*[@class='waves-effect waves-light red darken-2 btn']");
	private By addAtask = By.xpath("//*[@class='waves-effect waves-light red darken-2 btn modal-trigger']");
	private By cmpTituloTask = By.name("title");
	private By cmpContarDetalhes = By.name("text");
	private By btnSaveTarefa = By.xpath("//*[contains(text(),'Save')]");
	private By comboStatus = By.name("done");
	private By cmpValidarTarefa = By.xpath("//span[@class='title']");
	String tituloDaTarefa = "a";

	public void acessarPaginaInicialDoSite() {
		servicos.Driver.getInstance();
	}

	public void clicarBotaoSignUpNow() {
		clicar(this.btnSignUpNow);	
	}

	public void preencherNome(String nome){
		limpaEInsereTextoWait(nome, cmpNome);
	}

	public void preencherLoginDesejado(String login) {
		limpaEInsereTextoWait(login, cmpLogin);		
	}
	public void preencherSenhaDesejada(String password) {
		limpaEInsereTextoWait(password,cmpPassword);
	}

	public void clicarSaveCadastro() {
		clicar(this.btnSaveCadastro);
		espera(1000);	
	}
	
	public void validandoCadastro() {
		try {
			if(acharElemento(btnAdicionarNovaTarefa).isDisplayed()) {
				System.out.println("Cadastro Realizado");
			}
		}
		catch (Exception cadastroNegado) {
			System.out.println("Cadastro já existente! Informe novos dados ou faça o login...");
		}
	}

	public void clicarBtnAdicionarNovaTarefa() {
		espera(3000);
		clicar(this.btnAdicionarNovaTarefa);
	}

	public void clicarAddTask() {
		espera(1000);
		clicar(this.addAtask);
		
	}

	public void informarOTituloDaTarefa(String titleOfThisTask) {
		limpaEInsereTextoWait(titleOfThisTask, this.cmpTituloTask);
		tituloDaTarefa = acharElemento(this.cmpTituloTask).getText();
		System.out.println(tituloDaTarefa);
		System.out.print(tituloDaTarefa);
		System.out.println("é para mostrar algo");
	}
	public void informarDataLimite() {
		 espera(10000);		
		}

		public void informarTempoLimite() {
			espera(10000);		
		}
	public void contarDetalhesDaTarefa(String tellUsMoreAboutIt) {
		limpaEInsereTextoWait(tellUsMoreAboutIt, this.cmpContarDetalhes);
		
	}
	
	public void informaStatusDaTarefa(String itsDone) {
		scroll(this.comboStatus);
		espera(3000);
		selecionarComboPorTextoVisivel(comboStatus, itsDone);	
		espera(3000);
	}
	public void clicarSaveTarefa() {
		clicar(this.btnSaveTarefa);
		
	}

	public void validoMinhaTarefa() {
		espera(1000);
		String nomeDaTarefaValidacao = acharElemento(this.cmpValidarTarefa).getText();
		System.out.println(nomeDaTarefaValidacao);
		try {
			if(nomeDaTarefaValidacao == tituloDaTarefa) {
				assertTrue(true);
			}
			
		} catch (Exception e) {
			System.out.println("Problema na Validação");
			assertTrue(false);
		}
		
	}

}
