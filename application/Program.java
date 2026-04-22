package application;

import entities.Funcionario;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class Program {

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        List<Funcionario> listadeFuncionarios = new ArrayList<>();

        System.out.print("Quantas pessoas serão registradas? ");
        int numeroPessoasRegistradas = sc.nextInt();

        for (int i = 0; i < numeroPessoasRegistradas; i++) {
            System.out.printf("Funcionário #%d:\n", i + 1);
            System.out.print("Id: ");
            Integer idFuncionario = sc.nextInt();
            while (verificarIDExistente(listadeFuncionarios, idFuncionario)) {
                System.out.print("Esse ID já foi registrado!\n Digite um ID novo: ");
                idFuncionario = sc.nextInt();
            }
            System.out.print("Nome: ");
            String nomeFuncionario = sc.next();
            sc.nextLine();
            System.out.print("Salário: ");
            Double salarioFuncionario = sc.nextDouble();

            Funcionario funcionario = new Funcionario(idFuncionario, nomeFuncionario, salarioFuncionario);

            listadeFuncionarios.add(funcionario);
        }

        System.out.print("Digite o id do funcionário que terá um aumento no salário: ");
        int idAumento = sc.nextInt();
        Integer posicao = obterPosicaoElementoLista(listadeFuncionarios, idAumento);
        if (posicao == null) {
            System.out.print("Esse Id nao existe!");
        } else {
            System.out.print("Digite a porcentagem do aumento: ");
            double porcentagem = sc.nextDouble();
            listadeFuncionarios.get(posicao).adicionarSalario(porcentagem);
        }

        // Outra alternativa seria colocar Funcionario funcionario = list.stream().filter(x -> x.getId() == id.findFirst().orElse(null);

        System.out.println("Lista De Funcionários:");
        for (Funcionario funcionarios : listadeFuncionarios) {
            System.out.println(funcionarios);
        }
    }

    private static Integer obterPosicaoElementoLista(List<Funcionario> list, int id) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == id) {
                return i;
            }
            return null;
        }
        return 0;
    }

    private static Boolean verificarIDExistente(List<Funcionario> list, int id) {
        Funcionario funcionario = list.stream().filter(x -> x.getId() == id).findFirst().orElse(null);
        return funcionario != null;
    }
}
