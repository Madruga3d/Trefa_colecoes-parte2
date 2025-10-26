import java.util.*;
import java.util.ArrayList;
import java.util.List;

public class Tarefaspt2_colecoes {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        List<String> masculino = new ArrayList<>(Arrays.asList("João", "Carlos", "Roberto", "Adriano", "carlos"));
        List<String> feminino = new ArrayList<>(Arrays.asList("Joana", "joana", "Roberta", "Laura", "Isabel"));

        System.out.println("Deseja consultar a lista de alunos? (sim/não)");
        String resposta = input.nextLine().trim().toLowerCase();

        if (resposta.equals("sim")) {

            System.out.println("Deseja consultar a lista de alunos do sexo masculino ou feminino?");
            String genero = input.nextLine().trim().toLowerCase();

            List<String> listaEscolhida = null;

            if (genero.equals("masculino")) {
                listaEscolhida = masculino;
            } else if (genero.equals("feminino")) {
                listaEscolhida = feminino;
            } else {
                System.out.println("Gênero inválido. Encerrando o programa.");
                input.close();
                return;
            }

            System.out.println("Deseja consultar todos os alunos ou apenas um nome específico?");
            System.out.println("Digite 'todos' ou 'especifico':");
            String tipoConsulta = input.nextLine().trim().toLowerCase();

            if (tipoConsulta.equals("todos")) {
                System.out.println("\nLista de alunos do sexo " + genero + ":");
                for (String nome : listaEscolhida) {
                    System.out.println("- " + nome);
                }

            } else if (tipoConsulta.equals("especifico")) {
                System.out.println("Digite o nome do aluno que deseja consultar:");
                String nomeBusca = input.nextLine().trim();

                if (listaEscolhida.contains(nomeBusca)) {
                    System.out.println("O aluno " + nomeBusca + " está na lista de " + genero + ".");
                } else {
                    System.out.println("O nome " + nomeBusca + " não foi encontrado na lista de " + genero + ".");
                }

            } else {
                System.out.println("Opção inválida. Encerrando o programa.");
            }

        } else {
            System.out.println("Consulta cancelada. Programa encerrado.");
        }

        input.close();
    }
}