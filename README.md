# Plataforma de cursos: modelagem orientada a objetos em Java

Atividade da disciplina **Object-Oriented Programming and Java Web Development** (FIAP, Sistemas de Informação, 2026).

O projeto modela uma plataforma de cursos online: cursos com aulas, turmas com alunos e o progresso de cada aluno. O foco é praticar composição de objetos e coleções.

## Modelo de classes

```mermaid
classDiagram
    class Curso {
        String titulo
        String descricao
        ArrayList~Aula~ aulas
        String instrutorResposavel
    }
    class Aula {
        String titulo
        String conteudo
    }
    class Turma {
        String sigla
        Curso curso
        ArrayList~Aluno~ alunos
    }
    class Aluno {
        String nome
        String email
    }
    class Progresso {
        Aluno aluno
        Curso curso
        Aula aulaAtual
        LocalTime minutagem
        int aulasAssistidas
    }
    Curso "1" --> "*" Aula
    Turma "1" --> "1" Curso
    Turma "1" --> "*" Aluno
    Progresso --> Aluno
    Progresso --> Curso
    Progresso --> Aula : aula atual
```

## Como executar

**IntelliJ IDEA:** abra a pasta do repositório, marque `src` como *Sources Root* (se o IntelliJ não fizer isso sozinho) e rode a classe `Main`.

**Terminal (Java 17 ou superior):**

```bash
javac -d out src/*.java
java -cp out Main
```

O `Main` cria o curso "SI", a turma "2SIZ" com um aluno e registra o progresso dele na primeira aula.

## Conceitos praticados

- Classes, objetos e atributos
- Composição (um curso é formado por aulas)
- Coleções com `ArrayList`
- Uso de `java.time.LocalTime`

## Autor

**William Cardoso**, RM 567157 · [Portfólio](https://cardosowilliam168-lgtm.github.io/portfolio/)
