package br.ufpb.Empresa;
import java.util.Scanner;

public class SistemaEscala {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        FuncionarioServico servico = new FuncionarioServico();

        int opcao;

        do {
            System.out.println("\n-------SISTEMA DE ESCALAS -------");
            System.out.println("1 -Cadastrar funcionário");
            System.out.println("2 -Definir escala");
            System.out.println("3 -Pesquisar funcionário");
            System.out.println("4 -Listar funcionários");
            System.out.println("5 -Consultar funcionários por dia");
            System.out.println("6 -Consultar funcionários por setor");
            System.out.println("7 -Remover funcionário");
            System.out.println("8 -Salvar e sair");
            System.out.println("--------------------------------------");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            if (opcao == 1) {
                System.out.println("Cadastro de funcionário");

            } else if (opcao == 2) {
                System.out.println("Definir escala");

            } else if (opcao == 3) {
                System.out.println("Pesquisar funcionário");

            } else if (opcao == 4) {
                System.out.println("Listar funcionários");

            } else if (opcao == 5) {
                System.out.println("Consultar por dia");

            } else if (opcao == 6) {
                System.out.println("Consultar por setor");

            } else if (opcao == 7) {
                System.out.println("Remover funcionário");

            } else if (opcao == 8) {
                System.out.println("Saindo do sistema...");

            } else {
                System.out.println("Opção inválida!");
            }

        scanner.close();
    }
}