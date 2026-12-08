package br.ufpb.Empresa;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class SistemaEscala {

    private static final String ARQUIVO_DADOS = "funcionarios.txt";

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        FuncionarioServico servico = new FuncionarioServico();

        // Recupera os dados salvos antes de exibir o menu.
        try {
            servico.carregarDados(ARQUIVO_DADOS);
            System.out.println("Dados carregados com sucesso.");
        } catch (IOException e) {
            System.out.println("Não foi possível carregar os dados: " + e.getMessage());
        }

        int opcao = 0;

        do {

            System.out.println("\n---------------------------------------");
            System.out.println("           SISTEMA DE ESCALAS");
            System.out.println("------------------------------------------");
            System.out.println("1 - Cadastrar funcionário");
            System.out.println("2 - Definir escala");
            System.out.println("3 - Pesquisar funcionário");
            System.out.println("4 - Listar funcionários");
            System.out.println("5 - Consultar funcionários por dia");
            System.out.println("6 - Consultar funcionários por setor");
            System.out.println("7 - Remover funcionário");
            System.out.println("8 - Salvar e sair");
            System.out.println("------------------------------------");
            System.out.print("Escolha uma opção: ");

            String entrada = scanner.nextLine();

            try {
                opcao = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcao = 0;
            }

            if (opcao == 1) {

                System.out.println("\n--- CADASTRO DE FUNCIONÁRIO ---");

                System.out.print("Nome: ");
                String nome = scanner.nextLine();

                System.out.print("Matrícula: ");
                String matricula = scanner.nextLine();

                System.out.print("Setor: ");
                String setor = scanner.nextLine();

                try {
                    servico.cadastrarFuncionario(nome, matricula, setor);
                    System.out.println("\nFuncionário cadastrado com sucesso!");
                } catch (FuncionarioJaCadastradoException e) {
                    System.out.println("\nErro: " + e.getMessage());
                }

            } else if (opcao == 2) {

                System.out.println("\n--- DEFINIR ESCALA ---");

                System.out.print("Digite a matrícula do funcionário: ");
                String matricula = scanner.nextLine();

                System.out.println("Digite os dias de trabalho separados por vírgula.");
                System.out.print("Exemplo: segunda, quarta, sexta: ");
                String trabalho = scanner.nextLine();

                System.out.println("Digite os dias de folga separados por vírgula.");
                System.out.print("Exemplo: terça, quinta, sábado, domingo: ");
                String folga = scanner.nextLine();

                ArrayList<String> diasTrabalho = converterDias(trabalho);
                ArrayList<String> diasFolga = converterDias(folga);

                Escala escala = new Escala(diasTrabalho, diasFolga);

                try {
                    servico.definirEscala(matricula, escala);
                    System.out.println("\nEscala definida com sucesso!");
                } catch (FuncionarioInexistenteException e) {
                    System.out.println("\nErro: " + e.getMessage());
                }

            } else if (opcao == 3) {

                System.out.println("\n--- PESQUISAR FUNCIONÁRIO ---");

                System.out.print("Digite a matrícula: ");
                String matricula = scanner.nextLine();

                try {
                    Funcionarios funcionario = servico.pesquisarFuncionario(matricula);
                    exibirFuncionario(funcionario);
                } catch (FuncionarioInexistenteException e) {
                    System.out.println("\nErro: " + e.getMessage());
                }

            } else if (opcao == 4) {

                System.out.println("\n--- LISTA DE FUNCIONÁRIOS ---");

                ArrayList<Funcionarios> lista = servico.listarFuncionarios();
                exibirFuncionarios(lista);

            } else if (opcao == 5) {

                System.out.println("\n--- CONSULTAR POR DIA ---");

                System.out.print("Digite o dia da semana: ");
                String dia = scanner.nextLine().trim().toLowerCase();

                ArrayList<Funcionarios> resultado =
                        servico.consultarFuncionariosPorDia(dia);

                System.out.println("\nFuncionários que trabalham em " + dia + ":");
                exibirFuncionarios(resultado);

            } else if (opcao == 6) {

                System.out.println("\n--- CONSULTAR POR SETOR ---");

                System.out.print("Digite o setor: ");
                String setor = scanner.nextLine();

                ArrayList<Funcionarios> resultado =
                        servico.consultarFuncionariosPorSetor(setor);

                System.out.println("\nFuncionários do setor " + setor + ":");
                exibirFuncionarios(resultado);

            } else if (opcao == 7) {

                System.out.println("\n--- REMOVER FUNCIONÁRIO ---");

                System.out.print("Digite a matrícula do funcionário: ");
                String matricula = scanner.nextLine();

                try {
                    servico.removerFuncionario(matricula);
                    System.out.println("\nFuncionário removido com sucesso!");
                } catch (FuncionarioInexistenteException e) {
                    System.out.println("\nErro: " + e.getMessage());
                }

            } else if (opcao == 8) {

                try {
                    servico.salvarDados(ARQUIVO_DADOS);
                    System.out.println("\nDados salvos com sucesso!");
                    System.out.println("Encerrando o Sistema de Escalas...");
                } catch (IOException e) {
                    System.out.println("\nErro ao salvar os dados: " + e.getMessage());
                    System.out.println("O sistema será encerrado sem confirmar o salvamento.");
                }

            } else {

                System.out.println("\nOpção inválida! Digite um número de 1 a 8.");
            }

        } while (opcao != 8);

        scanner.close();
    }

    private static ArrayList<String> converterDias(String texto) {

        ArrayList<String> dias = new ArrayList<>();

        if (texto == null || texto.trim().isEmpty()) {
            return dias;
        }

        String[] partes = texto.split(",");

        for (String parte : partes) {
            String dia = parte.trim().toLowerCase();
            if (!dia.isEmpty()) {
                dias.add(dia);
            }
        }

        return dias;
    }

    private static void exibirFuncionarios(ArrayList<Funcionarios> lista) {

        if (lista.isEmpty()) {
            System.out.println("\nNenhum funcionário encontrado.");
        } else {
            for (Funcionarios funcionario : lista) {
                exibirFuncionario(funcionario);
            }
        }
    }

    private static void exibirFuncionario(Funcionarios funcionario) {

        System.out.println("\n----------------------------------------");
        System.out.println("Nome: " + funcionario.getNome());
        System.out.println("Matrícula: " + funcionario.getMatricula());
        System.out.println("Setor: " + funcionario.getSetor());

        if (funcionario.getEscala() != null) {
            System.out.println("Dias de trabalho: "
                    + String.join(", ", funcionario.getEscala().getDiasTrabalho()));

            System.out.println("Dias de folga: "
                    + String.join(", ", funcionario.getEscala().getDiasFolga()));
        } else {
            System.out.println("Escala: Ainda não definida.");
        }

        System.out.println("----------------------------------------");
    }
}
