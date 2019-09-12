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
	private By cmpDataLimite = By.name("date");
	private By btnFecharDataLimite = By.xpath("//*[@data-close='true']");
	private By btnClicaOpcaoHoje = By.xpath("//*[@class='btn-flat picker__today waves-effect']");
	private By cmpTmpLimite = By.name("time");
	private By btnFecharTempoLimite = By.xpath("//*[@class='btn-flat picker__close'][2]");
	String tituloDaTarefa;

	public void acessarPaginaInicialDoSite() {
		servicos.Driver.getInstance();
	}

	public void clicarBotaoSignUpNow() {
		esperarAteElementoEstarClicavel(this.btnSignUpNow);
		clicar(this.btnSignUpNow);
	}

	public void preencherNome(String nome) {
		limpaEInsereTexto(nome, cmpNome);
	}

	public void preencherLoginRandom() {
		String loginRandom = geraStringRandomica(10);
		limpaEInsereTexto(loginRandom, cmpLogin);
	}

	public void preencherSenhaDesejada(String password) {
		limpaEInsereTexto(password, cmpPassword);
	}

	public void clicarSaveCadastro() {
		clicar(this.btnSaveCadastro);
		espera(2000);
	}

	public void validandoCadastro() {
		try {
			if (acharElemento(btnAdicionarNovaTarefa).isDisplayed()) {
				System.out.println("Cadastro Realizado");
			}
		} catch (Exception cadastroNegado) {
			System.out.println("Cadastro já existente! Informe novos dados ou faça o login...");
		}
	}

	public void clicarBtnAdicionarNovaTarefa() {
		esperarAteElementoEstarClicavel(this.btnAdicionarNovaTarefa);
		clicar(this.btnAdicionarNovaTarefa);
	}

	public void clicarAddTask() {
		esperarAteElementoEstarClicavel(this.addAtask);
		clicar(this.addAtask);

	}
	public String informarOTituloDaTarefa(String titleOfThisTask) {
		esperarAteElementoEstarClicavel(this.cmpTituloTask);
		limpaEInsereTexto(titleOfThisTask, this.cmpTituloTask);
		this.tituloDaTarefa = titleOfThisTask;
		return tituloDaTarefa;
	}

	public void informarDataLimite() {
		acharElemento(cmpDataLimite).click();
		clicar(this.btnClicaOpcaoHoje);
		clicar(this.btnFecharDataLimite);
	}

	public void informarTempoLimite() {
		clicar(this.cmpTmpLimite);
		clicar(this.btnFecharTempoLimite);
	}

	public void contarDetalhesDaTarefa() {
		String contarDetalhesRandom = geraStringRandomica(40);
		limpaEInsereTexto(contarDetalhesRandom, cmpContarDetalhes);

	}

	public void informaStatusDaTarefa(String itsDone) {
		scroll(this.comboStatus);
		espera(1500);
		selecionarComboPorTextoVisivel(comboStatus, itsDone);
	}

	public void clicarSaveTarefa() {
		clicar(this.btnSaveTarefa);

	}

	public void validoMinhaTarefa() {
		esperarAteElementoEstarClicavel(this.cmpValidarTarefa);
		espera(1000);
		String nomeDaTarefaValidacao = acharElemento(this.cmpValidarTarefa).getText();
		System.out.println("campo titulo da tarefa: " + tituloDaTarefa);
		System.out.println("campo título da tarefa no 'My tasks' para validação final: " + nomeDaTarefaValidacao);
		try {
			assertTrue(nomeDaTarefaValidacao.equals(tituloDaTarefa));
		} catch (Exception e) {
			assertTrue(false);
		}
		
	}

}
