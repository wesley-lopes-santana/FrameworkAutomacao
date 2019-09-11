package fazendo_Login_E_Criando_E_Visualizando_Task;

import cucumber.api.java.es.Dado;
import cucumber.api.java.gl.E;
import cucumber.api.java.it.Quando;
import cucumber.api.java.pt.Então;

public class TaskSteps {

	private static TaskPageObject taskPage;

	public TaskSteps() {

		taskPage = new TaskPageObject();
	}

	@Dado("que acesso o site")
	public void acessarOSite() {
		taskPage.acessarPaginaInicialDoSite();
	}

	@E("clico na opcao 'OK,I WANNA SIGN UP NOW' para fazer meu cadastro")
	public void clicarBotaoParaFazerCadastro() {
		taskPage.clicarBotaoSignUpNow();

	}

	@E("eu preencho meus dados de nome \"([^\"]*)\"$")
	public void preencherCampoNomeDesejado(String name) throws InterruptedException {
		taskPage.preencherNome(name);

	}

	@E("o login que sera utilizado")
	public void gerarCampoLoginDesejado() {
		// login gerado de forma aleatória
		taskPage.preencherLoginRandom();

	}

	@E("a senha que desejo \"([^\"]*)\"$")
	public void preencherCampoSenhaDesejada(String password) {
		taskPage.preencherSenhaDesejada(password);
	}

	@E("clico em Save para enviar os meus dados para o site")
	public void clicarSaveParaEnviarDadosDeCadastro() {

		taskPage.clicarSaveCadastro();
		taskPage.validandoCadastro();
	}

	@Quando("eu clico no botao 'LETS ADD SOME TASKS' para adicionar uma nova tarefa")
	public void clicarNoBotaoParaAdicionarNovaTarefa() {
		taskPage.clicarBtnAdicionarNovaTarefa();
	}

	@E("clico no botao 'ADD A TASK'")
	public void clicarNoBotaoParaAdicionarTarefa() {
		taskPage.clicarAddTask();
	}

	@E("informo o titulo da tarefa \"([^\"]*)\"$")
	public void informarTituloDaTarefa(String titleOfThisTask) {
		taskPage.informarOTituloDaTarefa(titleOfThisTask);
	}

	@E("a data limite \"([^\"]*)\"$")
	public void informarDataLimite(String dateLimit) {
		taskPage.informarDataLimite();
	}

	@E("o tempo limite \"([^\"]*)\"$")
	public void informarTempoLimite(String timeLimit) {
		taskPage.informarTempoLimite();
	}

	@E("conto mais detalhes sobre a tarefa")
	public void contarDetalhesSobreATarefa() {
		// descrição dos detalhes da tarefa sendo gerada de forma aleatória
		taskPage.contarDetalhesDaTarefa();
	}

	@E("informo se ja esta feita ou nao \"([^\"]*)\"$")
	public void informarSeTarefaEstaFeitaOuNao(String itsDone) {
		taskPage.informaStatusDaTarefa(itsDone);
	}

	@E("clico em 'Save' para enviar as informacoes da nova tarefa ao site")
	public void clicarSaveEEnviarInfosDaNovaTarefa() {
		taskPage.clicarSaveTarefa();
	}

	@Então("eu visualizo e valido a minha tarefa")
	public void visualizarEValidarMinhaTarefa() {
		taskPage.validoMinhaTarefa();
	}
	//
}
