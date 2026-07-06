// Diz que esta classe faz parte do pacote model, junto com as outras classes de dados do banco
package model;

/**
 * Representa uma conta poupança bancária.
 *
 * <p>Herda de {@link Conta} e trabalha apenas com o saldo disponível,
 * sem limite de cheque especial. Sua regra mensal é aplicar rendimento
 * sobre o saldo, em vez de cobrar tarifa.</p>
 */
// Cria a classe ContaPoupanca, que herda todos os dados e comportamentos de Conta
public class ContaPoupanca extends Conta {

    // Guarda a taxa de rendimento mensal (0,5%); é fixa e igual para todas as contas poupança
    private static final double TAXA_RENDIMENTO_MENSAL = 0.005;

    // Cria o construtor da conta poupança
    public ContaPoupanca(int agencia, int numero, Titular titular, double saldo) {
        // Chama o construtor da classe mãe (Conta) para preencher os dados básicos
        super(agencia, numero, titular, saldo);
    }

    /**
     * A conta poupança usa o comportamento padrão de saque de {@link Conta}
     * (considera apenas o saldo disponível), então não precisa sobrescrever
     * o método — reaproveita a implementação da classe mãe.
     */

    /**
     * Regra mensal da conta poupança: aplica rendimento sobre o saldo.
     */
    // Avisa que este método está implementando o método abstrato aplicarAtualizacaoMensal() da classe mãe
    @Override
    // Cria a regra mensal específica da conta poupança
    public void aplicarAtualizacaoMensal() {
        // Soma ao saldo o rendimento calculado (saldo vezes a taxa mensal)
        this.saldo += this.saldo * TAXA_RENDIMENTO_MENSAL;
    }

    // Avisa que este método está sobrescrevendo o toString() da classe mãe
    @Override
    // Cria a versão de texto da conta poupança, reaproveitando o texto da classe mãe
    public String toString() {
        // Monta o texto final juntando o rótulo com os dados vindos da classe mãe
        return "[Conta Poupança] " + super.toString();
    }
}
