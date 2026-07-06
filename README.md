# Sistema Bancário em Java (Maven)

Projeto didático de Programação Orientada a Objetos, desenvolvido a partir do
"Projeto 02 — Sistema Bancário em Java" usado em sala de aula.

## Requisitos

- Java 17 ou superior (JDK)
- Maven 3.6+

## Estrutura do projeto

```
sistema-bancario
├── pom.xml
├── README.md
└── src
    ├── main
    │   └── java
    │       ├── app
    │       │   └── App.java
    │       └── model
    │           ├── Conta.java            (classe abstrata)
    │           ├── ContaCorrente.java
    │           ├── ContaPoupanca.java
    │           ├── Titular.java          (composição)
    │           └── Tributavel.java       (interface)
    └── test
        └── java
            └── model
                └── ContaTest.java        (testes unitários JUnit 5)
```

## Como executar

### 1. Compilar o projeto

```bash
mvn compile
```

### 2. Rodar os testes unitários

```bash
mvn test
```

### 3. Executar o programa (menu interativo + demonstração)

```bash
mvn exec:java
```

### 4. Gerar um JAR executável

```bash
mvn package
java -jar target/sistema-bancario.jar
```

## O que o programa faz

Ao rodar, o `App` primeiro executa uma **demonstração automática** (criação de
contas, depósito, saque usando limite, transferência, atualização mensal,
tratamento de erros), e depois abre um **menu interativo** no console onde
você pode:

1. Criar conta corrente
2. Criar conta poupança
3. Depositar
4. Sacar
5. Transferir
6. Listar contas
7. Aplicar atualização mensal em uma conta
0. Sair

## Conceitos de POO trabalhados

| Conceito        | Onde aparece                                              |
|-----------------|------------------------------------------------------------|
| Classe abstrata | `Conta` não pode ser instanciada diretamente                |
| Método abstrato | `aplicarAtualizacaoMensal()`, implementado por cada filha    |
| Herança         | `ContaCorrente` e `ContaPoupanca` estendem `Conta`           |
| Sobrescrita     | `ContaCorrente.sacar()` sobrescreve o saque padrão           |
| Encapsulamento  | Atributos privados/protegidos com getters controlados        |
| Composição      | `Conta` **tem um** `Titular` (não é apenas uma `String`)      |
| Interface       | `Tributavel` define o contrato `calcularTaxa()`               |
| Polimorfismo    | `transferir()` chama `sacar()` de forma polimórfica          |

## Regras de negócio implementadas

- **Depósito**: só aceita valores positivos.
- **Saque (Conta / ContaPoupanca)**: exige saldo suficiente.
- **Saque (ContaCorrente)**: pode usar o saldo e, se necessário, o limite.
  Ao usar o limite, cobra uma taxa de operação de 2% sobre a parte
  utilizada do limite.
- **Transferência**: saca da origem e deposita no destino (não permite
  transferir para a própria conta).
- **Atualização mensal**:
  - `ContaCorrente`: cobra tarifa fixa de manutenção (R$ 12,00).
  - `ContaPoupanca`: aplica rendimento de 0,5% sobre o saldo.
- **Tributavel**: `ContaCorrente` implementa a interface e expõe
  `calcularTaxa()`, retornando o valor da tarifa mensal.

## Possíveis evoluções (sugeridas no material original)

- Persistência em banco de dados
- Autenticação de usuário
- Extrato/histórico de movimentações
- Lista de contas carregada de um arquivo ou banco
