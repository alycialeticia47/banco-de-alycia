// Diz que esta interface faz parte do pacote model, junto com as outras classes de dados do banco
package model;

/**
 * Contrato para objetos capazes de calcular uma taxa ou tributo próprio.
 *
 * <p>Qualquer classe que implemente esta interface se compromete a
 * fornecer uma regra de cálculo de taxa, independente da hierarquia
 * de herança em que ela esteja (é um contrato, não um parentesco).</p>
 */
// Cria a interface Tributavel: um contrato que qualquer classe pode assinar, sem precisar ser da mesma família de herança
public interface Tributavel {

    /**
     * Calcula a taxa ou tributo aplicável ao objeto.
     *
     * @return valor da taxa calculada
     */
    // Declara o método que toda classe "assinante" do contrato é obrigada a implementar
    double calcularTaxa();
}
