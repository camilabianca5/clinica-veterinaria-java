**NOME - Camila Bianca Alves Gonzaga**

# VetCare — Sistema de Gestão para Clínica Veterinária

Projeto acadêmico em **Java 17+**, com interface gráfica Swing e armazenamento em memória. Desenvolvido para demonstrar Programação Orientada a Objetos (POO), CRUD, validações e tratamento de exceções.

## Funcionalidades

- Cadastro, consulta, edição e exclusão de tutores.
- Cadastro, consulta, edição e exclusão de veterinários.
- Cadastro, consulta, edição e exclusão de animais.
- Cadastro, consulta, edição e exclusão de consultas.
- Histórico de atendimentos por meio da lista de consultas, com data/hora, animal, veterinário, observações e status.
- Confirmação antes de excluir registros.
- Validações de campos obrigatórios, e-mail, status da consulta e vínculos entre registros.
- Proteção contra exclusão de tutores, veterinários ou animais que possuam registros vinculados.
- Mensagens de sucesso, avisos e tratamento de entradas inválidas.

## Conceitos de POO aplicados

- **Classes e objetos:** `Tutor`, `Veterinario`, `Animal`, `Consulta` e `ClinicaService`.
- **Encapsulamento:** atributos privados e métodos públicos de acesso/modificação.
- **Herança:** `Tutor` e `Veterinario` herdam de `Pessoa`; `Consulta` herda de `Atendimento`.
- **Polimorfismo:** `Consulta` implementa seu comportamento específico para o método abstrato `getTipo()` herdado de `Atendimento`; `Tutor` e `Veterinario` sobrescrevem `getIdentificador()` e `toString()`.
- **Classe abstrata e interface:** `Pessoa` e `Atendimento` são abstratas; `Identificavel` é uma interface.
- **Coleções:** listas `ArrayList` guardam os registros durante a execução.
- **CRUD:** operações de criação, leitura, atualização e exclusão nas quatro áreas.
- **Tratamento de exceções:** regras inválidas geram `IllegalArgumentException`, capturada e apresentada na interface gráfica.

## Requisitos

- JDK 17 ou superior.
- Windows, Linux ou macOS com ambiente gráfico.

## Como executar

### Opção 1 — Terminal

Abra o terminal na pasta do projeto e execute:

```bash
javac -encoding UTF-8 -d out src/br/com/clinicavet/*.java
java -cp out br.com.clinicavet.Main
```

No Windows, esses comandos também podem ser executados no Prompt de Comando ou PowerShell, desde que o JDK esteja instalado e `javac`/`java` estejam no PATH.

### Opção 2 — IDE

1. Abra a pasta `ClinicaVeterinariaJava` no IntelliJ IDEA, Eclipse ou outra IDE Java.
2. Configure o JDK 17 ou superior.
3. Marque `src` como pasta de fontes, se a IDE solicitar.
4. Execute a classe `br.com.clinicavet.Main`.

## Ordem recomendada para testar

1. Cadastre um tutor com documento, nome, telefone e e-mail válidos.
2. Cadastre um veterinário com CRMV, nome, telefone, e-mail e especialidade.
3. Cadastre um animal e informe o documento exato de um tutor existente.
4. Cadastre uma consulta usando o nome exato do animal e o CRMV exato do veterinário.
5. Teste edição, exclusão, cancelamento de consulta e mensagens de validação.

Os vínculos são digitados como texto para manter o projeto simples. Use os mesmos valores cadastrados (documento do tutor, nome do animal e CRMV do veterinário).

## Armazenamento

Os dados são mantidos **somente em memória**. Ao fechar a aplicação, os cadastros são perdidos. Isso é intencional, pois a atividade permite armazenamento em memória e não exige banco de dados. Para uma versão futura, pode-se implementar persistência em arquivo ou banco de dados.

## Estrutura

```text
ClinicaVeterinariaJava/
├── README.md
└── src/
    └── br/com/clinicavet/
        ├── Identificavel.java
        ├── Pessoa.java
        ├── Tutor.java
        ├── Veterinario.java
        ├── Animal.java
        ├── Atendimento.java
        ├── Consulta.java
        ├── ClinicaService.java
        └── Main.java
```

## Limitações conhecidas

- Não usa banco de dados nem salva dados após fechar.
- Datas e horários são informados em texto livre; recomenda-se o formato `dd/MM/aaaa HH:mm`.
- O vínculo do animal usa o nome, portanto, para uma versão mais robusta, o ideal seria adicionar um identificador único para cada animal.
- É um projeto acadêmico demonstrativo, não um sistema pronto para armazenar dados clínicos reais.
