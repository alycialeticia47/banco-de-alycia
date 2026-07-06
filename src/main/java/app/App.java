// Diz que esta classe faz parte do pacote app, onde fica o programa principal
package app;

// Importa a classe Conta, o modelo geral de conta bancária
import model.Conta;
// Importa a classe ContaCorrente, usada para criar contas correntes
import model.ContaCorrente;
// Importa a classe ContaPoupanca, usada para criar contas poupança
import model.ContaPoupanca;
// Importa a classe Titular, usada para representar o dono da conta
import model.Titular;

// Importa o ArrayList, uma lista dinâmica que cresce conforme itens são adicionados
import java.util.ArrayList;
// Importa a interface List, usada para declarar a variável de forma mais genérica
import java.util.List;
// Importa a classe Locale, usada para configurar formato de números e textos no padrão brasileiro
import java.util.Locale;
// Importa o Scanner, usado para ler o que o usuário digita no console
import java.util.Scanner;

/**
 * Classe principal do Sistema Bancário.
 *
 * <p>Ao executar, o programa primeiro roda uma demonstração automática
 * (equivalente aos testes originais feitos "na mão" no App), e depois
 * abre um menu interativo para o usuário criar contas e testar as
 * operações livremente.</p>
 */
// Cria a classe App, que contém o método main (ponto de partida do programa)
public class App {

    // Cria uma lista para guardar todas as contas criadas durante a execução do programa
    private static final List<Conta> contas = new ArrayList<>();
    // Cria um leitor de teclado para capturar o que o usuário digita
    private static final Scanner scanner = new Scanner(System.in);

    // Cria o método main, que é executado automaticamente quando o programa roda
    public static void main(String[] args) {
        // Define o idioma/formato padrão como português do Brasil (afeta como números são exibidos)
        Locale.setDefault(Locale.of("pt", "BR"));

        // Imprime uma linha decorativa no console
        System.out.println("=======================================");
        // Imprime o título da seção de demonstração
        System.out.println("   SISTEMA BANCÁRIO - DEMONSTRAÇÃO");
        // Imprime outra linha decorativa seguida de uma linha em branco
        System.out.println("=======================================\n");
        // Chama o método que executa a demonstração automática do sistema
        demonstracaoAutomatica();

        // Imprime uma linha em branco e outra linha decorativa
        System.out.println("\n=======================================");
        // Imprime o título da seção do menu interativo
        System.out.println("   SISTEMA BANCÁRIO - MENU INTERATIVO");
        // Imprime mais uma linha decorativa
        System.out.println("=======================================");
        // Chama o método que abre o menu interativo para o usuário
        menuInterativo();

        // Imprime a mensagem de despedida ao final do programa
        System.out.println("\nEncerrando o sistema. Até logo!");
        // Fecha o leitor de teclado para liberar os recursos usados
        scanner.close();
    }

    // ----------------------------------------------------------------
    // Demonstração automática (equivalente aos testes do documento original)
    // ----------------------------------------------------------------

    // Cria o método que executa uma sequência de operações de exemplo automaticamente
    private static void demonstracaoAutomatica() {
        // Cria o titular chamado Chico com um CPF de exemplo
        Titular titularChico = new Titular("Chico", "111.111.111-11");
        // Cria o titular chamado Toin com outro CPF de exemplo
        Titular titularToin = new Titular("Toin", "222.222.222-22");

        // Cria uma conta corrente para o Chico com saldo 500 e limite 300
        ContaCorrente chico = new ContaCorrente(1, 1001, titularChico, 500.0, 300.0);
        // Cria uma conta poupança para o Toin com saldo 200
        ContaPoupanca toin = new ContaPoupanca(1, 1002, titularToin, 200.0);

        // Adiciona a conta do Chico na lista geral de contas
        contas.add(chico);
        // Adiciona a conta do Toin na lista geral de contas
        contas.add(toin);

        // Imprime um título indicando que as contas foram criadas
        System.out.println("--- Contas criadas ---");
        // Imprime os dados da conta do Chico (chama automaticamente o toString())
        System.out.println(chico);
        // Imprime os dados da conta do Toin (chama automaticamente o toString())
        System.out.println(toin);

        // Imprime um título indicando a próxima operação
        System.out.println("\n--- Depósito de R$ 100,00 na conta do Chico ---");
        // Deposita 100 reais na conta do Chico
        chico.depositar(100.0);
        // Imprime a conta do Chico atualizada após o depósito
        System.out.println(chico);

        // Imprime um título indicando a próxima operação
        System.out.println("\n--- Saque de R$ 700,00 na conta do Chico (usa o limite) ---");
        // Saca 700 reais da conta do Chico, o que obriga o uso do limite
        chico.sacar(700.0);
        // Imprime a conta do Chico atualizada após o saque
        System.out.println(chico);

        // Imprime um título indicando a próxima operação
        System.out.println("\n--- Transferência de R$ 50,00 do Chico para o Toin ---");
        // Transfere 50 reais da conta do Chico para a conta do Toin
        chico.transferir(toin, 50.0);
        // Imprime a conta do Chico atualizada após a transferência
        System.out.println(chico);
        // Imprime a conta do Toin atualizada após a transferência
        System.out.println(toin);

        // Imprime um título indicando a próxima operação
        System.out.println("\n--- Aplicando atualização mensal (tarifa / rendimento) ---");
        // Aplica a atualização mensal na conta do Chico (cobra tarifa, pois é conta corrente)
        chico.aplicarAtualizacaoMensal();
        // Aplica a atualização mensal na conta do Toin (aplica rendimento, pois é conta poupança)
        toin.aplicarAtualizacaoMensal();
        // Imprime a conta do Chico atualizada após a tarifa mensal
        System.out.println(chico);
        // Imprime a conta do Toin atualizada após o rendimento mensal
        System.out.println(toin);

        // Imprime um título indicando a próxima operação
        System.out.println("\n--- Taxa cobrada pela conta corrente (Tributavel) ---");
        // Imprime a taxa mensal calculada pela conta corrente do Chico
        System.out.printf("Taxa mensal da conta do Chico: R$ %.2f%n", chico.calcularTaxa());

        // Imprime um título indicando um teste de erro
        System.out.println("\n--- Tentando sacar um valor negativo (deve gerar erro tratado) ---");
        // Inicia um bloco que tenta executar um código que pode falhar
        try {
            // Tenta sacar um valor negativo, o que deve gerar um erro
            chico.sacar(-10.0);
        // Captura o erro esperado caso o valor seja inválido
        } catch (IllegalArgumentException e) {
            // Imprime a mensagem do erro capturado
            System.out.println("Erro esperado: " + e.getMessage());
        }

        // Imprime um título indicando outro teste de erro
        System.out.println("\n--- Tentando sacar mais do que saldo + limite (deve gerar erro tratado) ---");
        // Inicia outro bloco que tenta executar um código que pode falhar
        try {
            // Tenta sacar um valor absurdamente alto, maior que saldo e limite juntos
            chico.sacar(999999.0);
        // Captura o erro esperado caso não haja saldo nem limite suficiente
        } catch (IllegalStateException e) {
            // Imprime a mensagem do erro capturado
            System.out.println("Erro esperado: " + e.getMessage());
        }
    }

    // ----------------------------------------------------------------
    // Menu interativo
    // ----------------------------------------------------------------

    // Cria o método que exibe e controla o menu interativo do sistema
    private static void menuInterativo() {
        // Declara a variável que vai guardar a opção escolhida pelo usuário
        int opcao;
        // Inicia um laço do-while, que executa pelo menos uma vez antes de checar a condição
        do {
            // Chama o método que imprime as opções do menu na tela
            exibirMenu();
            // Lê a opção digitada pelo usuário e guarda na variável opcao
            opcao = lerInteiro("Escolha uma opção: ");

            // Inicia uma estrutura de decisão baseada no valor da opção escolhida
            switch (opcao) {
                // Se a opção for 1, chama o método para criar uma conta corrente
                case 1 -> criarContaCorrente();
                // Se a opção for 2, chama o método para criar uma conta poupança
                case 2 -> criarContaPoupanca();
                // Se a opção for 3, chama o método para depositar em uma conta
                case 3 -> depositar();
                // Se a opção for 4, chama o método para sacar de uma conta
                case 4 -> sacar();
                // Se a opção for 5, chama o método para transferir entre contas
                case 5 -> transferir();
                // Se a opção for 6, chama o método para listar todas as contas cadastradas
                case 6 -> listarContas();
                // Se a opção for 7, chama o método para aplicar a atualização mensal em uma conta
                case 7 -> aplicarAtualizacaoMensalMenu();
                // Se a opção for 0, apenas avisa que o menu vai encerrar
                case 0 -> System.out.println("Saindo do menu...");
                // Se for qualquer outro valor, avisa que a opção é inválida
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        // Repete o laço enquanto a opção escolhida não for igual a 0 (sair)
        } while (opcao != 0);
    }

    // Cria o método responsável por imprimir a lista de opções do menu
    private static void exibirMenu() {
        // Imprime o cabeçalho do menu
        System.out.println("\n--------- MENU ---------");
        // Imprime a opção 1
        System.out.println("1 - Criar conta corrente");
        // Imprime a opção 2
        System.out.println("2 - Criar conta poupança");
        // Imprime a opção 3
        System.out.println("3 - Depositar");
        // Imprime a opção 4
        System.out.println("4 - Sacar");
        // Imprime a opção 5
        System.out.println("5 - Transferir");
        // Imprime a opção 6
        System.out.println("6 - Listar contas");
        // Imprime a opção 7
        System.out.println("7 - Aplicar atualização mensal em uma conta");
        // Imprime a opção para sair do menu
        System.out.println("0 - Sair");
        // Imprime uma linha final de decoração
        System.out.println("-------------------------");
    }

    // Cria o método que pergunta os dados e cria uma nova conta corrente
    private static void criarContaCorrente() {
        // Imprime o título da operação
        System.out.println("\n-- Criar Conta Corrente --");
        // Lê o número da agência digitado pelo usuário
        int agencia = lerInteiro("Agência: ");
        // Lê o número da conta digitado pelo usuário
        int numero = lerInteiro("Número da conta: ");
        // Lê o nome do titular digitado pelo usuário
        String nome = lerTexto("Nome do titular: ");
        // Lê o CPF do titular digitado pelo usuário
        String cpf = lerTexto("CPF do titular: ");
        // Lê o saldo inicial digitado pelo usuário
        double saldo = lerDouble("Saldo inicial: ");
        // Lê o valor do limite digitado pelo usuário
        double limite = lerDouble("Limite: ");

        // Inicia um bloco que tenta criar a conta, pois pode haver erro de validação
        try {
            // Cria o objeto Titular com os dados informados
            Titular titular = new Titular(nome, cpf);
            // Cria o objeto ContaCorrente com os dados informados
            ContaCorrente conta = new ContaCorrente(agencia, numero, titular, saldo, limite);
            // Adiciona a nova conta na lista geral de contas
            contas.add(conta);
            // Informa que a conta foi criada e mostra seus dados
            System.out.println("Conta criada com sucesso: " + conta);
        // Captura o erro caso algum dado informado seja inválido
        } catch (IllegalArgumentException e) {
            // Imprime a mensagem do erro capturado
            System.out.println("Erro ao criar conta: " + e.getMessage());
        }
    }

    // Cria o método que pergunta os dados e cria uma nova conta poupança
    private static void criarContaPoupanca() {
        // Imprime o título da operação
        System.out.println("\n-- Criar Conta Poupança --");
        // Lê o número da agência digitado pelo usuário
        int agencia = lerInteiro("Agência: ");
        // Lê o número da conta digitado pelo usuário
        int numero = lerInteiro("Número da conta: ");
        // Lê o nome do titular digitado pelo usuário
        String nome = lerTexto("Nome do titular: ");
        // Lê o CPF do titular digitado pelo usuário
        String cpf = lerTexto("CPF do titular: ");
        // Lê o saldo inicial digitado pelo usuário
        double saldo = lerDouble("Saldo inicial: ");

        // Inicia um bloco que tenta criar a conta, pois pode haver erro de validação
        try {
            // Cria o objeto Titular com os dados informados
            Titular titular = new Titular(nome, cpf);
            // Cria o objeto ContaPoupanca com os dados informados
            ContaPoupanca conta = new ContaPoupanca(agencia, numero, titular, saldo);
            // Adiciona a nova conta na lista geral de contas
            contas.add(conta);
            // Informa que a conta foi criada e mostra seus dados
            System.out.println("Conta criada com sucesso: " + conta);
        // Captura o erro caso algum dado informado seja inválido
        } catch (IllegalArgumentException e) {
            // Imprime a mensagem do erro capturado
            System.out.println("Erro ao criar conta: " + e.getMessage());
        }
    }

    // Cria o método que realiza um depósito através do menu
    private static void depositar() {
        // Pede ao usuário para escolher em qual conta depositar
        Conta conta = selecionarConta("Escolha a conta para depositar: ");
        // Se nenhuma conta válida foi escolhida, encerra o método aqui
        if (conta == null) return;

        // Lê o valor que o usuário quer depositar
        double valor = lerDouble("Valor a depositar: ");
        // Inicia um bloco que tenta realizar o depósito, pois pode haver erro
        try {
            // Chama o método depositar da conta escolhida
            conta.depositar(valor);
            // Informa que o depósito foi feito e mostra a conta atualizada
            System.out.println("Depósito realizado. " + conta);
        // Captura qualquer erro em tempo de execução relacionado ao depósito
        } catch (RuntimeException e) {
            // Imprime a mensagem do erro capturado
            System.out.println("Erro no depósito: " + e.getMessage());
        }
    }

    // Cria o método que realiza um saque através do menu
    private static void sacar() {
        // Pede ao usuário para escolher de qual conta sacar
        Conta conta = selecionarConta("Escolha a conta para sacar: ");
        // Se nenhuma conta válida foi escolhida, encerra o método aqui
        if (conta == null) return;

        // Lê o valor que o usuário quer sacar
        double valor = lerDouble("Valor a sacar: ");
        // Inicia um bloco que tenta realizar o saque, pois pode haver erro
        try {
            // Chama o método sacar da conta escolhida (usa a versão polimórfica correta)
            conta.sacar(valor);
            // Informa que o saque foi feito e mostra a conta atualizada
            System.out.println("Saque realizado. " + conta);
        // Captura qualquer erro em tempo de execução relacionado ao saque
        } catch (RuntimeException e) {
            // Imprime a mensagem do erro capturado
            System.out.println("Erro no saque: " + e.getMessage());
        }
    }

    // Cria o método que realiza uma transferência entre contas através do menu
    private static void transferir() {
        // Imprime um aviso pedindo a conta de origem
        System.out.println("Conta de origem:");
        // Pede ao usuário para escolher a conta de onde sairá o dinheiro
        Conta origem = selecionarConta("Escolha a conta de origem: ");
        // Se nenhuma conta válida foi escolhida, encerra o método aqui
        if (origem == null) return;

        // Imprime um aviso pedindo a conta de destino
        System.out.println("Conta de destino:");
        // Pede ao usuário para escolher a conta que vai receber o dinheiro
        Conta destino = selecionarConta("Escolha a conta de destino: ");
        // Se nenhuma conta válida foi escolhida, encerra o método aqui
        if (destino == null) return;

        // Lê o valor que o usuário quer transferir
        double valor = lerDouble("Valor a transferir: ");
        // Inicia um bloco que tenta realizar a transferência, pois pode haver erro
        try {
            // Chama o método transferir da conta de origem, passando o destino e o valor
            origem.transferir(destino, valor);
            // Informa que a transferência deu certo
            System.out.println("Transferência realizada com sucesso.");
            // Imprime a conta de origem atualizada
            System.out.println(origem);
            // Imprime a conta de destino atualizada
            System.out.println(destino);
        // Captura qualquer erro em tempo de execução relacionado à transferência
        } catch (RuntimeException e) {
            // Imprime a mensagem do erro capturado
            System.out.println("Erro na transferência: " + e.getMessage());
        }
    }

    // Cria o método que aplica a atualização mensal em uma conta escolhida pelo usuário
    private static void aplicarAtualizacaoMensalMenu() {
        // Pede ao usuário para escolher em qual conta aplicar
        Conta conta = selecionarConta("Escolha a conta para aplicar a atualização mensal: ");
        // Se nenhuma conta válida foi escolhida, encerra o método aqui
        if (conta == null) return;

        // Chama o método polimórfico que aplica a regra mensal certa (tarifa ou rendimento)
        conta.aplicarAtualizacaoMensal();
        // Informa que a atualização foi aplicada e mostra a conta atualizada
        System.out.println("Atualização aplicada. " + conta);
    }

    // Cria o método que mostra todas as contas cadastradas no sistema
    private static void listarContas() {
        // Imprime o título da listagem
        System.out.println("\n-- Contas cadastradas --");
        // Verifica se a lista de contas está vazia
        if (contas.isEmpty()) {
            // Avisa que ainda não existem contas
            System.out.println("Nenhuma conta cadastrada ainda.");
            // Encerra o método aqui, pois não há nada para listar
            return;
        }
        // Percorre todas as posições da lista de contas, uma por uma
        for (int i = 0; i < contas.size(); i++) {
            // Imprime o índice da conta junto com seus dados
            System.out.println(i + " - " + contas.get(i));
        }
    }

    // Cria o método que pede ao usuário para escolher uma conta pelo índice
    private static Conta selecionarConta(String mensagem) {
        // Verifica se a lista de contas está vazia
        if (contas.isEmpty()) {
            // Avisa que ainda não existem contas
            System.out.println("Não há contas cadastradas ainda.");
            // Retorna nulo, indicando que nenhuma conta pôde ser escolhida
            return null;
        }
        // Mostra a lista de contas para o usuário poder escolher pelo número
        listarContas();
        // Lê o índice da conta escolhida pelo usuário
        int indice = lerInteiro(mensagem);
        // Verifica se o índice informado está fora dos limites da lista
        if (indice < 0 || indice >= contas.size()) {
            // Avisa que o índice escolhido não existe
            System.out.println("Índice de conta inválido.");
            // Retorna nulo, indicando que a escolha foi inválida
            return null;
        }
        // Retorna a conta correspondente ao índice escolhido
        return contas.get(indice);
    }

    // ----------------------------------------------------------------
    // Utilitários de leitura de entrada
    // ----------------------------------------------------------------

    // Cria o método utilitário para ler um número inteiro do teclado, com validação
    private static int lerInteiro(String mensagem) {
        // Inicia um laço infinito, que só termina quando o valor digitado é válido
        while (true) {
            // Imprime a mensagem pedindo a informação, sem pular linha
            System.out.print(mensagem);
            // Lê a linha digitada pelo usuário e remove espaços extras das bordas
            String entrada = scanner.nextLine().trim();
            // Inicia um bloco que tenta converter o texto digitado em número
            try {
                // Converte o texto para inteiro e retorna o valor, encerrando o laço
                return Integer.parseInt(entrada);
            // Captura o erro caso o texto digitado não seja um número válido
            } catch (NumberFormatException e) {
                // Avisa o usuário e o laço repete, pedindo novamente
                System.out.println("Entrada inválida. Digite um número inteiro.");
            }
        }
    }

    // Cria o método utilitário para ler um número decimal do teclado, com validação
    private static double lerDouble(String mensagem) {
        // Inicia um laço infinito, que só termina quando o valor digitado é válido
        while (true) {
            // Imprime a mensagem pedindo a informação, sem pular linha
            System.out.print(mensagem);
            // Lê a linha digitada, remove espaços e troca vírgula por ponto (padrão dos números em Java)
            String entrada = scanner.nextLine().trim().replace(",", ".");
            // Inicia um bloco que tenta converter o texto digitado em número decimal
            try {
                // Converte o texto para double e retorna o valor, encerrando o laço
                return Double.parseDouble(entrada);
            // Captura o erro caso o texto digitado não seja um número válido
            } catch (NumberFormatException e) {
                // Avisa o usuário e o laço repete, pedindo novamente
                System.out.println("Entrada inválida. Digite um número (use ponto ou vírgula para decimais).");
            }
        }
    }

    // Cria o método utilitário para ler um texto simples do teclado
    private static String lerTexto(String mensagem) {
        // Imprime a mensagem pedindo a informação, sem pular linha
        System.out.print(mensagem);
        // Lê a linha digitada pelo usuário, remove espaços extras e retorna o texto
        return scanner.nextLine().trim();
    }
}
