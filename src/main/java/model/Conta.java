// Diz que esta classe faz parte do "pacote" model, ou seja, do grupo de classes que representam os dados do banco
package model;

/**
 * Representa uma conta bancária genérica.
 *
 * <p>Esta classe é <b>abstrata</b> porque, na prática, um cliente nunca
 * possui uma "Conta" pura — ele possui um tipo específico, como
 * {@link ContaCorrente} ou {@link ContaPoupanca}. A classe {@code Conta}
 * serve como modelo (contrato + comportamento comum) para as contas
 * concretas, mas não deve ser instanciada diretamente.</p>
 */
// Cria uma classe abstrata chamada Conta: ela serve de "molde" para outras contas, mas não pode ser usada sozinha
public abstract class Conta {

    // Guarda o número da agência; "final" significa que não pode mudar depois de definido
    private final int agencia;
    // Guarda o número da conta; também não pode ser alterado depois de criado
    private final int numero;
    // Guarda o objeto Titular (dono da conta) — isso é composição, a Conta "tem um" Titular
    private Titular titular;
    // Guarda o saldo da conta; "protected" permite que as classes filhas acessem diretamente
    protected double saldo;

    // Cria o construtor da conta, usado apenas pelas classes filhas
    protected Conta(int agencia, int numero, Titular titular, double saldo) {
        // Verifica se o titular não foi informado
        if (titular == null) {
            // Lança um erro avisando que toda conta precisa de um dono
            throw new IllegalArgumentException("A conta precisa de um titular.");
        }
        // Verifica se o saldo inicial é negativo
        if (saldo < 0) {
            // Lança um erro porque não faz sentido começar com saldo negativo
            throw new IllegalArgumentException("O saldo inicial não pode ser negativo.");
        }
        // Guarda o valor recebido de agência dentro do atributo da classe
        this.agencia = agencia;
        // Guarda o valor recebido de número da conta dentro do atributo da classe
        this.numero = numero;
        // Guarda o objeto Titular recebido dentro do atributo da classe
        this.titular = titular;
        // Guarda o saldo inicial recebido dentro do atributo da classe
        this.saldo = saldo;
    }

    // ----------------------------------------------------------------
    // Operações comuns a qualquer conta
    // ----------------------------------------------------------------

    /**
     * Deposita um valor na conta.
     *
     * @param valor valor a depositar; deve ser positivo
     */
    // Cria o método usado para depositar dinheiro na conta
    public void depositar(double valor) {
        // Verifica se o valor informado é zero ou negativo
        if (valor <= 0) {
            // Lança um erro porque depósito precisa ser positivo
            throw new IllegalArgumentException("Não é possível depositar um valor negativo ou zero.");
        }
        // Soma o valor depositado ao saldo atual da conta
        this.saldo += valor;
    }

    /**
     * Saca um valor da conta, considerando apenas o saldo disponível.
     *
     * <p>Este é o comportamento padrão. Classes filhas podem sobrescrever
     * este método para considerar regras próprias (por exemplo, um
     * limite de cheque especial em {@link ContaCorrente}).</p>
     *
     * @param valor valor a sacar; deve ser positivo e não maior que o saldo
     */
    // Cria o método usado para sacar dinheiro da conta (comportamento padrão)
    public void sacar(double valor) {
        // Verifica se o valor informado é zero ou negativo
        if (valor <= 0) {
            // Lança um erro porque saque precisa ser positivo
            throw new IllegalArgumentException("Não é possível sacar um valor negativo ou zero.");
        }
        // Verifica se o valor pedido é maior do que o saldo disponível
        if (valor > saldo) {
            // Lança um erro porque não há dinheiro suficiente
            throw new IllegalStateException("Saldo insuficiente para realizar o saque.");
        }
        // Subtrai o valor sacado do saldo atual da conta
        this.saldo -= valor;
    }

    /**
     * Transfere um valor desta conta para a conta de destino.
     *
     * <p>A lógica é: sacar da conta de origem (esta) e depositar na
     * conta de destino. Usa o método {@code sacar()} polimórfico, então
     * cada tipo de conta aplica sua própria regra de saque durante a
     * transferência.</p>
     *
     * @param destino conta que vai receber o valor
     * @param valor   valor a transferir
     */
    // Cria o método usado para transferir dinheiro desta conta para outra
    public void transferir(Conta destino, double valor) {
        // Verifica se a conta de destino não foi informada
        if (destino == null) {
            // Lança um erro porque é preciso indicar para onde transferir
            throw new IllegalArgumentException("A conta de destino não pode ser nula.");
        }
        // Verifica se a conta de destino é a própria conta (comparando os objetos)
        if (destino == this) {
            // Lança um erro porque não faz sentido transferir para si mesmo
            throw new IllegalArgumentException("Não é possível transferir para a própria conta.");
        }
        // Chama o método sacar (de forma polimórfica: usa a versão da classe filha, se houver)
        this.sacar(valor);
        // Deposita o mesmo valor na conta de destino
        destino.depositar(valor);
    }

    /**
     * Regra de atualização mensal específica de cada tipo de conta.
     *
     * <p>Método abstrato: obriga cada classe filha a implementar sua
     * própria regra. Por exemplo, {@code ContaCorrente} pode cobrar
     * tarifa mensal, enquanto {@code ContaPoupanca} pode aplicar
     * rendimento.</p>
     */
    // Declara um método abstrato: cada conta filha é obrigada a criar sua própria versão desse método
    public abstract void aplicarAtualizacaoMensal();

    // ----------------------------------------------------------------
    // Getters
    // ----------------------------------------------------------------

    // Cria um método para ler o valor da agência de fora da classe
    public int getAgencia() {
        // Retorna o número da agência guardado no objeto
        return agencia;
    }

    // Cria um método para ler o número da conta de fora da classe
    public int getNumero() {
        // Retorna o número da conta guardado no objeto
        return numero;
    }

    // Cria um método para ler o titular da conta de fora da classe
    public Titular getTitular() {
        // Retorna o objeto Titular guardado no objeto
        return titular;
    }

    // Cria um método para ler o saldo da conta de fora da classe
    public double getSaldo() {
        // Retorna o saldo atual guardado no objeto
        return saldo;
    }

    // Avisa que este método está reescrevendo (sobrescrevendo) um método da classe Object
    @Override
    // Cria um método que transforma os dados da conta em um texto legível
    public String toString() {
        // Monta um texto formatado com os dados principais da conta
        return String.format(
                // Define o modelo do texto, com espaços reservados para cada valor
                "Agência: %04d | Conta: %06d | Titular: %s | Saldo: R$ %.2f",
                // Passa os valores reais que vão preencher o modelo de texto
                agencia, numero, titular, saldo
        );
    }
}
