# Measurement Conversion System v2.0

## Sobre o Projeto

Este projeto foi desenvolvido durante meus estudos de Java com o objetivo de praticar conceitos fundamentais de Programação Orientada a Objetos (POO).

O sistema permite registrar medições experimentais utilizando unidades do Sistema Internacional (SI) e do Sistema Imperial. Sempre que uma unidade imperial é informada, ela é automaticamente convertida para sua unidade equivalente do Sistema Internacional.

Nesta segunda versão do projeto, foi realizada uma refatoração com foco em encapsulamento, construtores e boas práticas de orientação a objetos.

---

## Funcionalidades

* Cadastro de medições experimentais.
* Armazenamento de observações, valores e unidades.
* Conversão automática de unidades imperiais para unidades do Sistema Internacional.
* Geração de relatórios de experimentos.
* Tratamento de observações nulas.
* Criação de experimentos com títulos personalizados.
* Organização das responsabilidades entre classes.

---

## Conversões Implementadas

| Unidade Imperial | Unidade SI      |
| ---------------- | --------------- |
| ft (Feet)        | m (Metro)       |
| lb (Pounds)      | kg (Quilograma) |
| F (Fahrenheit)   | K (Kelvin)      |

---

## Conceitos Aplicados

### Programação Orientada a Objetos

* Classes
* Objetos
* Instanciação
* Encapsulamento
* Construtores
* Sobrecarga de Construtores (Constructor Overloading)
* Métodos
* Atributos
* Associação entre Objetos

### Encapsulamento

Nesta versão os atributos foram protegidos utilizando o modificador de acesso `private`.

O acesso aos dados passou a ocorrer por meio de métodos getters e setters, seguindo uma das práticas mais utilizadas no desenvolvimento orientado a objetos.

Exemplo:

```java
private String summary;

public String getSummary() {
    return summary;
}
```

---

### Construtores

Foram implementados construtores para inicializar objetos já com valores válidos.

Exemplo:

```java
Measurement measurement =
        new Measurement("Initial Weight", 24.57, "kg");
```

Também foi aplicada sobrecarga de construtores na classe `Experiment`.

```java
public Experiment() {
    this("New Experiment");
}

public Experiment(String summary) {
    this.summary = summary;
}
```

---

### Estruturas de Dados

* Arrays de Objetos
* Arrays de Strings
* Arrays de Tipos Primitivos
* Percurso utilizando `for`
* Percurso utilizando `for-each`

---

### Estruturas de Controle

* If / Else
* Operador Ternário
* Switch Expression
* Loops com For

---

### Manipulação de Strings

* Concatenação
* Comparação com `equals()`
* Tratamento de valores nulos

---

## Estrutura do Projeto

### Measurement

Representa uma medição individual.

Responsabilidades:

* Armazenar observação.
* Armazenar valor.
* Armazenar unidade.
* Validar unidades.
* Converter unidades imperiais.
* Disponibilizar acesso aos dados através de getters.

---

### Experiment

Representa um experimento.

Responsabilidades:

* Armazenar um conjunto de medições.
* Adicionar novas medições.
* Gerar relatórios.
* Armazenar o resumo do experimento.

---

### Lab

Classe responsável pela execução da aplicação.

Responsabilidades:

* Criar experimentos.
* Adicionar medições.
* Exibir relatórios.

---

## Evolução da Versão 1.0 para a 2.0

### Versão 1.0

* Atributos públicos.
* Inicialização através de métodos setters.
* Menor encapsulamento.

### Versão 2.0

* Atributos privados.
* Uso de getters.
* Uso de construtores.
* Sobrecarga de construtores.
* Melhor organização orientada a objetos.
* Código mais próximo de aplicações reais.

---

## Tecnologias Utilizadas

* Java
* IntelliJ IDEA
* Git
* GitHub

---

## Objetivo de Aprendizado

Este projeto foi utilizado para consolidar conceitos importantes de Java e Programação Orientada a Objetos, especialmente:

* Encapsulamento
* Construtores
* Sobrecarga de métodos e construtores
* Arrays de objetos
* Relacionamento entre classes
* Conversão de unidades
* Organização e modelagem de sistemas orientados a objetos

A versão 2.0 representa uma evolução da implementação inicial, aplicando práticas mais alinhadas ao desenvolvimento profissional em Java.
