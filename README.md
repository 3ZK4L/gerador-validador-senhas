# 🛡️ Sistema de Geração e Validação de Senhas Seguras (Java)

Este projeto consiste em uma ferramenta de linha de comando desenvolvida em **Java** que resolve dois problemas cruciais de segurança digital: a **geração automatizada de senhas ultra-seguras** e a **análise estrita da força de senhas criadas pelo usuário**. 

O foco principal do projeto foi aplicar os pilares da Orientação a Objetos de forma limpa, além de implementar boas práticas de cibersegurança e gerenciamento de fluxo de dados.

---

## 🚀 Funcionalidades

1. **Gerador Inteligente de Senhas (Menu 1):**
   * Garante, matematicamente, que toda senha gerada tenha **pelo menos** 1 letra maiúscula, 1 letra minúscula, 1 número e 1 caractere especial.
   * Permite que o usuário defina o comprimento da senha (mínimo de 4 caracteres).
   * Embaralha os caracteres finais para evitar padrões previsíveis.

2. **Validador Estrito de Força (Menu 2):**
   * Varre a senha caractere por caractere para identificar a presença de diferentes grupos de dados.
   * Aplica uma métrica rígida baseada em boas práticas de cibersegurança, onde o **comprimento (mínimo de 8 caracteres)** é mandatório para que a senha atinja o nível máximo de proteção.

---

## 🧠 Decisões Técnicas & Diferenciais (O que há sob o capô)

Este projeto foi desenhado pensando em contornar problemas comuns de lógica e segurança:

* **`SecureRandom` em vez de `Random`:** Para a geração dos índices aleatórios, foi utilizada a classe `java.security.SecureRandom`. Diferente do `Random` comum (que é pseudo-aleatório e previsível), o `SecureRandom` gera dados criptograficamente fortes, ideais para segurança.
* **Algoritmo de Embaralhamento (`Collections.shuffle`):** Para que as senhas não começassem sempre com a mesma sequência (Maiúscula -> Minúscula -> Número -> Especial), os caracteres são armazenados em uma estrutura de lista e embaralhados dinamicamente antes de serem convertidos para a String final.
* **Gerenciamento de Buffer do Teclado:** Implementação de controle estrito sobre o objeto `Scanner`, utilizando limpezas de buffer (`scanner.nextLine()`) nos pontos exatos após leituras de inteiros (`nextInt()`), eliminando o clássico bug do Java de pular inputs de texto no console.
* **Mentalidade de Segurança Real:** O validador rejeita notas altas para senhas curtas (mesmo que bem misturadas). Essa foi uma decisão de design de software: computadores modernos quebram senhas curtas por força bruta em segundos, logo, o sistema não induz o usuário a um falso senso de segurança.

---

## 🛠️ Tecnologias e Conceitos Utilizados

* **Linguagem:** Java 17+
* **Estrutura de Repetição:** `do-while` para persistência do Menu Principal.
* **Estrutura de Condição:** `switch-case` para roteamento de opções e `if/else` independentes para contagem de pontuação.
* **Manipulação de Textos:** `StringBuilder` para concatenação eficiente em laços de repetição.
* **Validação de Tipos:** Métodos nativos da classe `Character` (`isUpperCase`, `isDigit`, etc.).

---

## 📂 Como Estruturar o Projeto

O código está dividido de forma organizada seguindo a responsabilidade única de cada classe:

* `GeradorSenha.java`: Contém as constantes dos grupos de caracteres e a lógica de sorteio/embaralhamento.
* `ValidadorSenha.java`: Contém as regras de pontuação e o motor de análise de caracteres.
* `Main.java`: Atua como a interface do usuário, controlando as entradas e saídas do console.

---

## 💻 Exemplo de Execução no Console

```text
====================================================
       🛡️  SISTEMA DE SEGURANÇA DE SENHAS  🛡️
====================================================
[ 1 ] Gerar Senha Aleatória Forte
[ 2 ] Validar Força de uma Senha
[ 3 ] Sair do Programa
Escolha uma opção: 2

--- 🔍 VALIDADOR DE SENHAS ---
Digite a senha que deseja analisar: @32aRt

======================================
📊 RESULTADO DA ANÁLISE:
静态 🟡 MÉDIA (Boa, mas pode melhorar adicionando mais símbolos ou tamanho)
======================================
