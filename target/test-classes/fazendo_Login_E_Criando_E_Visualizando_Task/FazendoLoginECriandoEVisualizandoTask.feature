#language: pt
	
	
Funcionalidade:
Eu como usuário final
  Quero acessar e me cadastrar no site do Julio de Lima
  Para criar uma nova tarefa e visualiza-la

 Esquema do Cenario: Fazendo Login E Criando E Visualizando Task
    Dado que acesso o site
    E clico na opcao 'OK,I WANNA SIGN UP NOW' para fazer meu cadastro
    E eu preencho meus dados de nome "<name>"
    E o login que desejo "<login>"
    E a senha que desejo "<password>"
    E clico em Save para enviar os meus dados para o site
    Quando eu clico no botao 'LETS ADD SOME TASKS' para adicionar uma nova tarefa
    E clico no botao ADD A TASK
    E informo o titulo da tarefa "<title of this task>"
    E a data limite "<date limit>"
    E o tempo limite "<time limit>"
    E conto mais detalhes sobre a tarefa "<tell us more about it>"
    E informo se ja esta feita ou nao "<its done?>"
    E clico em Save para enviar as informacoes da nova tarefa ao site
    Entao eu visualizo e valido a minha tarefa

    Exemplos: 
      | name      | login | password | title of this task | date limit | time limit | tell us more about it | its done? |
      | tola        |slksbmn |  testsx   |  aparecaaa         |            |            |    teste                   | Yes          |