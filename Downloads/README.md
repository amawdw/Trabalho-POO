# Trabalho-POO
Sistema de administração de escola 
Participantes: Arthur Monte, Luiz Lucena, Amanda Ribeiro
# Sistema de Gerenciamento de Turmas e Alunos

## Descrição
Este é um programa simples em Java para gerenciar turmas e alunos em um ambiente acadêmico. Ele permite criar turmas, adicionar/remover alunos, buscar por matrícula ou nome, calcular médias, ordenar listas e gerar relatórios básicos. O sistema é baseado em console e utiliza uma interface de menu para interagir com o usuário.

O código consiste em três classes principais:
- **Aluno**: Representa um aluno com nome, matrícula e nota.
- **Turma**: Gerencia uma lista de alunos, com métodos para adicionar, remover, buscar, ordenar e calcular estatísticas.
- **Main**: Contém o menu principal e a lógica de interação com o usuário.

Este código parece ter sido decompilado de arquivos .class, mas funciona como fonte Java padrão.

## Funcionalidades
- **Criar Turma**: Adicione novas turmas com nomes personalizados.
- **Selecionar Turma**: Escolha uma turma existente para operar.
- **Adicionar Aluno**: Insira nome, matrícula (única) e nota. Verifica duplicatas.
- **Listar Alunos**: Exibe informações de todos os alunos da turma selecionada.
- **Buscar por Matrícula**: Encontra um aluno específico pela matrícula.
- **Buscar por Nome**: Busca parcial e case-insensitive por parte do nome, retornando uma lista.
- **Remover Aluno**: Remove por matrícula.
- **Calcular Média da Turma**: Computa a média das notas dos alunos.
- **Ordenar por Nome**: Ordena a lista de alunos alfabeticamente pelo nome.
- **Ordenar por Nota**: Ordena a lista de alunos por nota em ordem decrescente.
- **Relatórios**: Mostra quantidade de alunos, aluno com maior nota e aluno com menor nota.
- **Sair**: Encerra o programa.

## Requisitos
- Java JDK 8 ou superior (o código usa recursos como streams e lambdas, compatíveis com Java 8+).
- Nenhum pacote externo é necessário; usa apenas bibliotecas padrão do Java (java.util, java.io).

## Como Executar
1. **Compilar o Código**:
   - Salve os arquivos como `Aluno.java`, `Turma.java` e `Main.java`.
   - No terminal, navegue até o diretório dos arquivos e execute:
     ```
     javac Aluno.java Turma.java Main.java
     ```

2. **Executar o Programa**:
   - Execute o comando:
     ```
     java Main
     ```
   - O menu principal será exibido. Escolha opções digitando números de 1 a 12.

3. **Exemplo de Uso**:
   - Crie uma turma (opção 1).
   - Selecione a turma (opção 2).
   - Adicione alunos (opção 3).
   - Liste ou busque (opções 4-6).
   - Saia com a opção 12.

## Estrutura do Código
### Classe `Aluno`
- Atributos: `nome` (String), `matricula` (int), `nota` (double).
- Métodos:
  - Construtor: Inicializa os atributos.
  - Getters/Setters: Para nome e nota (matrícula é imutável).
  - `exibirInfo()`: Imprime detalhes do aluno.

### Classe `Turma`
- Atributos: `nomeTurma` (String), `alunos` (ArrayList<Aluno>).
- Métodos:
  - Construtor: Inicializa nome e lista vazia.
  - `adicionarAluno(Aluno)`: Adiciona aluno, verificando duplicatas.
  - `listarAlunos()`: Lista todos os alunos.
  - `buscarAlunoPorMatricula(int)`: Busca por matrícula.
  - `buscarAlunoPorNome(String)`: Busca parcial por nome.
  - `removerAluno(int)`: Remove por matrícula.
  - `calcularMediaTurma()`: Calcula média das notas.
  - `ordenarPorNome()`: Ordena por nome.
  - `ordenarPorNota()`: Ordena por nota (decrescente).
  - `getMaiorNota()` / `getMenorNota()`: Retorna aluno com maior/menor nota.
  - `getQuantidadeAlunos()`: Retorna número de alunos.

### Classe `Main`
- Gerencia o loop do menu e processa opções.
- Usa `Scanner` para entrada do usuário.
- Mantém lista de turmas e turma atual selecionada.

## Limitações
- Não persiste dados (tudo é em memória; reiniciar o programa perde as informações).
- Não há validação avançada para entradas (ex.: notas negativas ou matrículas inválidas).
- Interface é puramente texto-based; sem GUI.
- Ordenações modificam a lista in-place.

## Melhorias Sugeridas
- Adicionar persistência com arquivos ou banco de dados (ex.: usar JSON ou SQLite).
- Implementar exceções para erros em vez de prints.
- Adicionar mais validações (ex.: nota entre 0 e 10).
- Criar uma interface gráfica com Swing ou JavaFX.

## Autor
- Este código foi reconstruído a partir de decompilação. Adaptado para fins educacionais.
