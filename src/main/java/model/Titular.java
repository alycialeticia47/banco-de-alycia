// Diz que esta classe faz parte do pacote model, junto com as outras classes de dados do banco
package model;

// Importa a classe utilitária Objects, usada para calcular o hashCode com segurança
import java.util.Objects;

/**
 * Representa o titular (dono) de uma conta bancária.
 *
 * <p>Esta classe existe para demonstrar <b>composição</b>: em vez de a
 * classe {@link Conta} guardar apenas um {@code String nome}, ela passa
 * a guardar um objeto {@code Titular} completo. A relação conceitual é:</p>
 *
 * <pre>
 *     Conta TEM UM Titular
 * </pre>
 */
// Cria a classe Titular, que representa a pessoa dona da conta
public class Titular {

    // Guarda o nome do titular; é privado para forçar o uso dos métodos getter/setter (encapsulamento)
    private String nome;
    // Guarda o CPF do titular; também é privado pelo mesmo motivo
    private String cpf;

    // Cria o construtor do Titular, recebendo nome e CPF
    public Titular(String nome, String cpf) {
        // Verifica se o nome não foi informado ou está vazio
        if (nome == null || nome.isBlank()) {
            // Lança um erro porque todo titular precisa ter nome
            throw new IllegalArgumentException("O nome do titular não pode ser vazio.");
        }
        // Verifica se o CPF não foi informado ou está vazio
        if (cpf == null || cpf.isBlank()) {
            // Lança um erro porque todo titular precisa ter CPF
            throw new IllegalArgumentException("O CPF do titular não pode ser vazio.");
        }
        // Guarda o nome recebido dentro do atributo da classe
        this.nome = nome;
        // Guarda o CPF recebido dentro do atributo da classe
        this.cpf = cpf;
    }

    // Cria um método para ler o nome do titular de fora da classe
    public String getNome() {
        // Retorna o nome guardado no objeto
        return nome;
    }

    // Cria um método para alterar o nome do titular de fora da classe
    public void setNome(String nome) {
        // Atualiza o nome guardado no objeto com o novo valor recebido
        this.nome = nome;
    }

    // Cria um método para ler o CPF do titular de fora da classe
    public String getCpf() {
        // Retorna o CPF guardado no objeto
        return cpf;
    }

    // Cria um método para alterar o CPF do titular de fora da classe
    public void setCpf(String cpf) {
        // Atualiza o CPF guardado no objeto com o novo valor recebido
        this.cpf = cpf;
    }

    // Avisa que este método está sobrescrevendo o toString() padrão da classe Object
    @Override
    // Cria a versão de texto do titular
    public String toString() {
        // Monta o texto juntando o nome e o CPF entre parênteses
        return nome + " (CPF: " + cpf + ")";
    }

    // Avisa que este método está sobrescrevendo o equals() padrão da classe Object
    @Override
    // Cria o método que compara se dois titulares são "iguais"
    public boolean equals(Object o) {
        // Se os dois objetos são exatamente o mesmo na memória, já retorna verdadeiro
        if (this == o) return true;
        // Se o objeto comparado não é um Titular, retorna falso
        if (!(o instanceof Titular)) return false;
        // Converte o objeto recebido para o tipo Titular, para poder comparar os atributos
        Titular titular = (Titular) o;
        // Considera dois titulares iguais quando o CPF é o mesmo
        return cpf.equals(titular.cpf);
    }

    // Avisa que este método está sobrescrevendo o hashCode() padrão da classe Object
    @Override
    // Cria o método que gera um código numérico baseado no titular
    public int hashCode() {
        // Gera o código usando apenas o CPF, coerente com o equals()
        return Objects.hash(cpf);
    }
}
