// Diz que esta classe faz parte do pacote model, junto com as outras classes de dados do banco
package model;

/**
 * Representa uma conta corrente bancária.
 *
 * <p>Herda os dados e comportamentos básicos de {@link Conta}, mas
 * sobrescreve o saque para permitir uso de um limite extra (cheque
 * especial), e implementa {@link Tributavel} porque cobra uma taxa de
 * operação sobre saques que utilizam o limite.</p>
 */
// Cria a classe ContaCorrente, que herda de Conta e também segue o contrato da interface Tributavel
public class ContaCorrente extends Conta implements Tributavel {

    // Guarda a taxa de 2% cobrada quando o cliente usa o limite; "static final" indica que é um valor fixo, igual para todas as contas
    private static final double TAXA_OPERACAO_SOBRE_LIMITE = 0.02;
    // Guarda o valor fixo da tarifa mensal cobrada de toda conta corrente
    private static final double TARIFA_MENSAL = 12.00;

    // Guarda o valor do limite (cheque especial) disponível para essa conta
    private double limite;

    // Cria o construtor da conta corrente, recebendo também o limite
    public ContaCorrente(int agencia, int numero, Titular titular, double saldo, double limite) {
        // Chama o construtor da classe mãe (Conta) para preencher os dados básicos
        super(agencia, numero, titular, saldo);
        // Verifica se o limite informado é negativo
        if (limite < 0) {
            // Lança um erro porque limite negativo não faz sentido
            throw new IllegalArgumentException("O limite não pode ser negativo.");
        }
        // Guarda o valor do limite dentro do atributo da classe
        this.limite = limite;
    }

    /**
     * Saque da conta corrente: pode usar o saldo e, se necessário, o
     * limite disponível. Caso o limite seja utilizado, uma taxa de
     * operação é cobrada sobre a parte que excedeu o saldo.
     */
    // Avisa que este método está sobrescrevendo o método sacar() da classe mãe Conta
    @Override
    // Cria a versão especial de saque da conta corrente, que pode usar o limite
    public void sacar(double valor) {
        // Verifica se o valor pedido é zero ou negativo
        if (valor <= 0) {
            // Lança um erro porque saque precisa ser positivo
            throw new IllegalArgumentException("Não é possível sacar um valor negativo ou zero.");
        }

        // Verifica se o saldo sozinho já é suficiente para cobrir o saque
        if (valor <= saldo) {
            // Saque comum, sem usar o limite: não há taxa.
            // Subtrai o valor sacado diretamente do saldo
            saldo -= valor;
            // Encerra o método aqui, pois não foi preciso usar o limite
            return;
        }

        // Parte do saque usa o limite: cobra taxa sobre essa parte.
        // Calcula quanto do saque vai precisar vir do limite (o que passou do saldo)
        double valorUsandoLimite = valor - saldo;
        // Calcula a taxa de 2% sobre a parte que usou o limite
        double taxa = valorUsandoLimite * TAXA_OPERACAO_SOBRE_LIMITE;
        // Soma o valor usado do limite com a taxa cobrada, para saber o total a descontar do limite
        double totalDescontadoDoLimite = valorUsandoLimite + taxa;

        // Verifica se mesmo com o limite não é possível cobrir o saque
        if (totalDescontadoDoLimite > limite) {
            // Lança um erro porque não há dinheiro suficiente nem no saldo nem no limite
            throw new IllegalStateException("Saldo e limite insuficientes para realizar o saque.");
        }

        // O saldo zera (foi todo usado no saque) e o limite absorve
        // tanto o valor que faltou quanto a taxa da operação.
        // Zera o saldo, já que ele foi todo utilizado no saque
        saldo = 0;
        // Desconta do limite o valor usado mais a taxa cobrada
        limite -= totalDescontadoDoLimite;
    }

    /**
     * Regra mensal da conta corrente: cobra uma tarifa fixa de manutenção.
     */
    // Avisa que este método está implementando o método abstrato aplicarAtualizacaoMensal() da classe mãe
    @Override
    // Cria a regra mensal específica da conta corrente
    public void aplicarAtualizacaoMensal() {
        // Desconta do saldo o valor fixo da tarifa mensal
        this.saldo -= TARIFA_MENSAL;
    }

    /**
     * Taxa cobrada pela conta corrente (implementação de {@link Tributavel}).
     * Aqui, representamos a tarifa mensal como a "taxa" da conta corrente.
     */
    // Avisa que este método está cumprindo o contrato definido pela interface Tributavel
    @Override
    // Cria o método exigido pela interface Tributavel
    public double calcularTaxa() {
        // Retorna o valor da tarifa mensal como sendo a taxa desta conta
        return TARIFA_MENSAL;
    }

    // Cria um método para ler o valor do limite de fora da classe
    public double getLimite() {
        // Retorna o limite disponível guardado no objeto
        return limite;
    }

    // Cria outro método com o mesmo propósito, usado nos testes para deixar a leitura mais clara
    public double getLimiteDisponivel() {
        // Retorna o limite disponível guardado no objeto
        return limite;
    }

    // Avisa que este método está sobrescrevendo o toString() da classe mãe
    @Override
    // Cria a versão de texto da conta corrente, reaproveitando o texto da classe mãe
    public String toString() {
        // Monta o texto final juntando o rótulo, os dados da classe mãe e o limite
        return "[Conta Corrente] " + super.toString() + String.format(" | Limite: R$ %.2f", limite);
    }
}
