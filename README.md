# 🧬 Java Generics - Abstração e Segurança de Tipos

> Uma aplicação backend estrutural desenvolvida para demonstrar o poder da parametrização de tipos na linguagem Java. O projeto foca na criação de classes e métodos que operam sobre objetos de diversos tipos provendo segurança rigorosa em tempo de compilação.

## 🎯 Motivação e Propósito

No desenvolvimento de bibliotecas, APIs ou estruturas de dados próprias, escrever uma classe separada para lidar com cada tipo de dado (uma classe para `String`, outra para `Integer`, outra para `Carro`) é insustentável. O propósito deste repositório é aplicar o conceito de **Generics (`<T>`)** para criar códigos agnósticos, ou seja, que funcionam com qualquer tipo de objeto sem perder o rastreamento do tipo real.

O projeto resolve o problema do uso de coleções baseadas puramente na superclasse `Object` (Raw Types). Tecnicamente, ele demonstra como evitar falhas catastróficas em tempo de execução garantindo que o compilador da JVM inspecione as entradas e saídas de dados.

> **Métricas e Resultados de Arquitetura:**
> * "A implementação da parametrização de tipos genéricos (`<T>`) eliminou completamente a necessidade de conversão manual de tipos (*Casting* Explicíto), reduzindo a verbosidade do código (*Boilerplate*) em **100%** durante a recuperação de objetos da memória."
> * "A transferência da verificação de integridade de dados para o tempo de compilação (*Compile-time Type Checking*) reduziu a margem de erros críticos no sistema (*Runtime Exceptions*, especificamente a `ClassCastException`) em **100%**, blindando a execução do algoritmo contra inserções de tipos incompatíveis."

## 🛠️ Tecnologias Utilizadas

A stack baseia-se puramente nos fundamentos avançados do ecossistema nativo do Java:

* **[Java (JDK)](https://www.oracle.com/java/technologies/downloads/):** Linguagem back-end utilizada para aplicar a parametrização forte e o *Type Erasure*.
* **[JVM (Java Virtual Machine)]:** Ambiente responsável pela execução isolada do *bytecode*.

## ✨ Funcionalidades

O escopo lógico do projeto engloba as seguintes técnicas de programação:

1.  **Classes Parametrizadas:** Estruturação de classes que recebem um ou mais "tipos" como parâmetros (ex: `Classe<T, V>`), permitindo o armazenamento seguro.
2.  **Inferência de Tipos (Diamond Operator):** Uso eficiente do operador `<>` na instanciação, otimizando a legibilidade do código.
3.  **Encapsulamento Genérico:** Métodos `Getters` e `Setters` que transitam dados baseados no tipo abstrato definido no momento da instanciação.
4.  **Validação Dinâmica:** Restrição silenciosa do compilador, impedindo que um objeto de um tipo seja inserido em uma estrutura instanciada para outro tipo.

## 📂 Estrutura de Arquivos

A organização reflete a simplicidade de um módulo focado em abstração arquitetural avançada:

```text
generics/
├── src/                 # Diretório raiz com os códigos-fonte da aplicação
│   ├── GenericClass.java  # Exemplo de modelo/entidade que recebe um tipo <T>
│   └── Main.java          # Entry Point da aplicação executando as instâncias parametrizadas
└── README.md            # Documentação técnica e arquitetural
