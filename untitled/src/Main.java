public class Main  {
    public static void main(String[] args) {



        Aula aula1 = new Aula();
        aula1.titulo = "Introdução à POO";
        aula1.conteudo = "PDF";

        Curso cursoSIZ = new Curso();
        cursoSIZ.aulas.add(aula1);
        cursoSIZ.titulo = "SI";
        cursoSIZ.descricao = "Melhor curso";
        cursoSIZ.instrutorResposavel = "Lucas";

        Aluno alunoSiz = new Aluno();
        alunoSiz.email = "Cardosowilliam168@gmail.com";
        alunoSiz.nome = "William";

        Turma turmaSiz  = new Turma();
        turmaSiz.sigla = "2SIZ";
        turmaSiz.alunos.add(alunoSiz);
        turmaSiz.curso = cursoSIZ;

        Progresso progAlun = new Progresso();
        progAlun.aluno = alunoSiz;
        progAlun.curso = cursoSIZ;
        progAlun.aulaAtual = aula1;
        progAlun.aulasAssistidas = 01;

        System.out.println(turmaSiz.alunos.get(0).nome);
        System.out.println(turmaSiz.curso.titulo);
        System.out.println(turmaSiz.curso);



    }
}


