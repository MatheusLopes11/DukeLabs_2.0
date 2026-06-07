# Measurement Conversion System

## Sobre o Projeto

Este projeto foi desenvolvido durante meus estudos de Java com o objetivo de praticar conceitos fundamentais de Programação Orientada a Objetos, manipulação de arrays, estruturas de repetição, métodos e conversão de unidades de medida.

O sistema permite registrar medições experimentais utilizando unidades do Sistema Internacional (SI) e do Sistema Imperial. Quando uma unidade imperial é informada, ela é automaticamente convertida para sua unidade equivalente do Sistema Internacional.

---

## Funcionalidades

* Registro de medições experimentais.
* Armazenamento de observações, valores e unidades.
* Validação de unidades do Sistema Internacional.
* Validação de unidades do Sistema Imperial.
* Conversão automática de:

  * Feet (ft) → Metros (m)
  * Pounds (lb) → Quilogramas (kg)
  * Fahrenheit (F) → Kelvin (K)
* Geração de relatórios de experimentos.
* Tratamento de observações nulas utilizando operador ternário.

---

## Conceitos Aplicados

Durante este exercício pratiquei:

### Programação Orientada a Objetos (POO)

* Criação de Classes
* Criação de Objetos
* Instanciação com o operador `new`
* Encapsulamento básico
* Atributos
* Métodos

### Estruturas de Dados

* Arrays de tipos primitivos
* Arrays de referências
* Percurso de arrays utilizando índices
* Percurso de arrays utilizando `for-each`

### Controle de Fluxo

* Estruturas condicionais (`if`)
* Estruturas condicionais encadeadas
* Operador Ternário
* Estrutura de repetição `for`
* Estrutura `switch expression`

### Métodos

* Criação de métodos
* Invocação de métodos
* Métodos com parâmetros
* Métodos com retorno (`String`, `double` e `boolean`)
* Reutilização de lógica através de métodos

### Strings

* Comparação utilizando `equals()`
* Concatenação de Strings

### Boas Práticas

* Utilização de constantes (`final`)
* Separação de responsabilidades entre classes
* Reutilização de código
* Organização de lógica em métodos específicos

---

## Estrutura do Projeto

### Measurement

Responsável por representar uma medição individual.

Contém:

* Nota/Descrição da medição
* Valor numérico
* Unidade de medida
* Métodos de validação
* Métodos de conversão

### Experiment

Responsável por armazenar e gerenciar um conjunto de medições.

Contém:

* Resumo do experimento
* Array de medições
* Geração de relatório

### Lab

Classe responsável pela execução do programa.

Contém:

* Método `main`
* Criação dos experimentos
* Inserção de medições
* Exibição dos relatórios

---

## Tecnologias Utilizadas

* Java
* JShell
* IntelliJ IDEA

---

## Objetivo de Aprendizado

Este exercício teve como foco consolidar conceitos fundamentais de Java e Programação Orientada a Objetos, especialmente:

* Instanciação de objetos
* Relacionamento entre classes
* Manipulação de arrays de objetos
* Conversão de dados
* Criação e reutilização de métodos
* Estruturação de aplicações orientadas a objetos

Foi um dos primeiros exercícios em que trabalhei com múltiplas classes interagindo entre si, simulando um pequeno sistema de gerenciamento de medições experimentais.
