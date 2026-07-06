// Diz que esta classe de teste faz parte do pacote model, testando as classes desse pacote
package model;

// Importa a anotação BeforeEach, que marca um método a rodar antes de cada teste
import org.junit.jupiter.api.BeforeEach;
// Importa a anotação Test, que marca um método como um teste unitário
import org.junit.jupiter.api.Test;

// Importa todos os métodos de verificação (assertEquals, assertThrows etc.) para uso direto
import static org.junit.jupiter.api.Assertions.*;

/**
 * Classe de testes unitários das contas bancárias.
 *
 * <p>Usa o JUnit 5 para verificar automaticamente se as regras de
 * depósito, saque, transferência e atualização mensal estão
 * funcionando como esperado em {@link ContaCorrente} e
 * {@link ContaPoupanca}.</p>
 */
// Cria a classe de testes ContaTest, responsável por validar o comportamento das contas
class ContaTest {

    // Guarda um titular de teste, reaproveitado em vários testes
    private Titular titular;
    // Guarda uma conta corrente de teste, recriada antes de cada teste
    private ContaCorrente contaCorrente;
    // Guarda uma conta poupança de teste, recriada antes de cada teste
    private ContaPoupanca contaPoupanca;

    // Avisa que este método deve rodar antes de cada teste, preparando o cenário
    @BeforeEach
    // Cria o método que prepara os objetos usados nos testes
    void setUp() {
        // Cria um titular de teste com nome e CPF fictícios
        titular = new Titular("Maria Teste", "000.000.000-00");
        // Cria uma conta corrente de teste com saldo 500 e limite 200
        contaCorrente = new ContaCorrente(1, 100, titular, 500.0, 200.0);
        // Cria uma conta poupança de teste com saldo 300
        contaPoupanca = new ContaPoupanca(1, 200, titular, 300.0);
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se um depósito com valor positivo funciona corretamente
    void deveDepositarValorPositivo() {
        // Deposita 100 reais na conta corrente de teste
        contaCorrente.depositar(100.0);
        // Verifica se o saldo final é 600 (500 + 100), com margem de erro de 0,001
        assertEquals(600.0, contaCorrente.getSaldo(), 0.001);
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se depósitos inválidos são rejeitados
    void naoDeveDepositarValorNegativoOuZero() {
        // Verifica se depositar um valor negativo lança o erro esperado
        assertThrows(IllegalArgumentException.class, () -> contaCorrente.depositar(-10.0));
        // Verifica se depositar zero também lança o erro esperado
        assertThrows(IllegalArgumentException.class, () -> contaCorrente.depositar(0.0));
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se um saque dentro do saldo disponível funciona na conta poupança
    void deveSacarDentroDoSaldoNaContaPoupanca() {
        // Saca 100 reais da conta poupança de teste
        contaPoupanca.sacar(100.0);
        // Verifica se o saldo final é 200 (300 - 100), com margem de erro de 0,001
        assertEquals(200.0, contaPoupanca.getSaldo(), 0.001);
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se um saque maior que o saldo é rejeitado na conta poupança
    void naoDeveSacarMaisQueOSaldoNaContaPoupanca() {
        // Verifica se sacar um valor absurdo lança o erro esperado
        assertThrows(IllegalStateException.class, () -> contaPoupanca.sacar(9999.0));
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se o saque usando o limite funciona corretamente na conta corrente
    void deveSacarUsandoLimiteNaContaCorrente() {
        // saldo 500, saca 600 -> usa 100 do limite
        // Saca 600 reais, valor maior que o saldo de 500, obrigando o uso do limite
        contaCorrente.sacar(600.0);
        // Verifica se o saldo zerou, já que todo ele foi usado
        assertEquals(0.0, contaCorrente.getSaldo(), 0.001, "Saldo deveria zerar antes de descontar a taxa");
        // Verifica se o limite diminuiu após o uso
        assertTrue(contaCorrente.getLimiteDisponivel() < 200.0, "O limite disponível deveria diminuir");
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se um saque maior que saldo somado ao limite é rejeitado
    void naoDeveSacarMaisQueSaldoMaisLimite() {
        // Verifica se sacar um valor maior que saldo + limite lança o erro esperado
        assertThrows(IllegalStateException.class, () -> contaCorrente.sacar(1000.0));
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se a transferência entre contas funciona corretamente
    void deveTransferirEntreContas() {
        // Transfere 100 reais da conta corrente para a conta poupança
        contaCorrente.transferir(contaPoupanca, 100.0);
        // Verifica se a conta corrente ficou com 400 (500 - 100)
        assertEquals(400.0, contaCorrente.getSaldo(), 0.001);
        // Verifica se a conta poupança ficou com 400 (300 + 100)
        assertEquals(400.0, contaPoupanca.getSaldo(), 0.001);
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se transferir para a própria conta é rejeitado
    void naoDeveTransferirParaAPropriaConta() {
        // Verifica se a tentativa lança o erro esperado
        assertThrows(IllegalArgumentException.class, () -> contaCorrente.transferir(contaCorrente, 10.0));
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se a conta poupança rende ao aplicar a atualização mensal
    void contaPoupancaDeveRenderMensalmente() {
        // Guarda o saldo da conta poupança antes da atualização
        double saldoAntes = contaPoupanca.getSaldo();
        // Aplica a atualização mensal, que deve gerar rendimento
        contaPoupanca.aplicarAtualizacaoMensal();
        // Verifica se o saldo aumentou após o rendimento
        assertTrue(contaPoupanca.getSaldo() > saldoAntes, "O saldo deveria aumentar após o rendimento");
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se a conta corrente cobra tarifa ao aplicar a atualização mensal
    void contaCorrenteDeveCobrarTarifaMensal() {
        // Guarda o saldo da conta corrente antes da atualização
        double saldoAntes = contaCorrente.getSaldo();
        // Aplica a atualização mensal, que deve cobrar a tarifa
        contaCorrente.aplicarAtualizacaoMensal();
        // Verifica se o saldo diminuiu após a cobrança da tarifa
        assertTrue(contaCorrente.getSaldo() < saldoAntes, "O saldo deveria diminuir após a tarifa");
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se a conta corrente calcula a taxa corretamente via interface Tributavel
    void contaCorrenteDeveCalcularTaxaComoTributavel() {
        // upcast para a interface
        // Guarda a conta corrente numa variável do tipo da interface, mostrando o polimorfismo
        Tributavel tributavel = contaCorrente;
        // Verifica se a taxa calculada é igual à tarifa mensal fixa (12,00)
        assertEquals(12.00, tributavel.calcularTaxa(), 0.001);
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se criar uma conta sem titular é rejeitado
    void naoDeveCriarContaComTitularNulo() {
        // Verifica se a criação lança o erro esperado
        assertThrows(IllegalArgumentException.class,
                // Tenta criar uma conta poupança passando titular nulo
                () -> new ContaPoupanca(1, 300, null, 100.0));
    }

    // Avisa que este método é um teste unitário
    @Test
    // Testa se criar uma conta com saldo inicial negativo é rejeitado
    void naoDeveCriarContaComSaldoInicialNegativo() {
        // Verifica se a criação lança o erro esperado
        assertThrows(IllegalArgumentException.class,
                // Tenta criar uma conta poupança com saldo inicial negativo
                () -> new ContaPoupanca(1, 300, titular, -50.0));
    }
}
