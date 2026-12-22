# Desafio Banco Digital — POO em Java (DIO)

Projeto desenvolvido como parte do bootcamp da **Digital Innovation One**, módulo de Programação Orientada a Objetos em Java.

## O desafio

Reforçar os quatro pilares da Programação Orientada a Objetos — **abstração**, **encapsulamento**, **herança** e **polimorfismo** — modelando um **banco digital** em Java com os tipos de conta mais comuns (Corrente e Poupança) e as operações usuais (sacar, depositar, transferir e consultar extrato).

## Diagrama de classes

```mermaid
classDiagram
    class IConta {
        <<interface>>
        +sacar(double valor)
        +depositar(double valor)
        +transferir(double valor, Conta destino)
        +imprimirExtrato()
    }

    class Conta {
        <<abstract>>
        -AGENCIA_PADRAO: int
        -SEQUENCIAL: int
        #agencia: int
        #numero: int
        #saldo: double
        #cliente: Cliente
        +sacar(double)
        +depositar(double)
        +transferir(double, Conta)
        #imprimirInfosComuns()
        +imprimirExtrato()*
    }

    class ContaCorrente {
        +imprimirExtrato()
    }

    class ContaPoupanca {
        +imprimirExtrato()
    }

    class Cliente {
        -nome: String
        +getNome()
        +setNome(String)
    }

    class Banco {
        -nome: String
        -contas: List~Conta~
        +getNome()
        +getContas()
    }

    Conta ..|> IConta
    ContaCorrente --|> Conta
    ContaPoupanca --|> Conta
    Conta "1" --> "1" Cliente
    Banco "1" --> "*" Conta
```

## Pilares da POO aplicados

- **Abstração** — a classe `Conta` é abstrata e define o contrato geral de uma conta bancária.
- **Encapsulamento** — atributos são `private`/`protected` e expostos apenas pelos métodos necessários.
- **Herança** — `ContaCorrente` e `ContaPoupanca` estendem `Conta`, reaproveitando lógica comum.
- **Polimorfismo** — `imprimirExtrato()` é redefinido em cada subclasse; uma referência do tipo `Conta` pode apontar para qualquer uma delas.

## Estrutura do projeto

```
desafio-banco-digital/
├── IConta.java           # interface de contrato
├── Conta.java            # classe abstrata base
├── ContaCorrente.java    # subclasse concreta
├── ContaPoupanca.java    # subclasse concreta
├── Cliente.java          # dados do titular
├── Banco.java            # agrega contas
├── Main.java             # demonstração de uso
└── README.md
```

## Como executar

Pré-requisito: JDK instalado (Java 8+).

```bash
javac *.java
java Main
```

### Saída esperada

```
=== Extrato Conta Corrente ===
Titular: Iury Rodrigues
Agência: 1
Número: 1
Saldo: 50,00
=== Extrato Conta Poupança ===
Titular: Iury Rodrigues
Agência: 1
Número: 2
Saldo: 50,00
```

## Autor

**Iury Rodrigues Correia de Siqueira** — [@IURYRCS](https://github.com/IURYRCS)
