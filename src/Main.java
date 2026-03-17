import java.util.*;

public class Main {
    public static void main(String[] args) {

        // Imports
        Scanner sc = new Scanner(System.in);

        // Objeto escola
        EscolaApp escola = new EscolaApp();

        escola.nomeEscola = "Eeep luiza de teodoro vieira";
        escola.cidade = "Pacatuba - CE";
        escola.quantidadeSalas = 9;

        // Objeto estudante
        Aluno estudante = new Aluno();

        System.out.println("Digite o seu nome: ");
        estudante.nome = sc.nextLine();

        estudante.matricula = 123;

        System.out.println("Digite a sua idade: ");
        estudante.idade = sc.nextInt();

        // Usando os metodos publicos
        escola.abrirEscola();
        escola.mostrarDadosEscola();

        estudante.exibirAluno();
        estudante.estudar();
        estudante.fazerProva();
        estudante.consultarResultado();

        escola.fecharEscola();
        sc.close();

    }
}