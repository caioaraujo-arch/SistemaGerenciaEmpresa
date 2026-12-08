package br.ufpb.Empresa;

import java.util.ArrayList;

public class FuncionarioServico {

    private ArrayList<Funcionarios> funcionarios = new ArrayList<>();

    public void cadastrarFuncionario(String nome, String matricula, String setor) {

        Funcionarios novo = new Funcionarios(nome, matricula, setor);

        if (funcionarios.contains(novo)) {
            System.out.println("Matrícula já cadastrada.");
            return;
        }

        funcionarios.add(novo);
        System.out.println("Funcionário cadastrado.");
    }

    public Funcionarios pesquisarFuncionario(String matricula) {

        for (Funcionarios funcionario : funcionarios) {
            if (funcionario.getMatricula().equals(matricula)) {
                return funcionario;
            }
        }

        return null;
    }

    public void listarFuncionarios() {

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }

        for (Funcionarios funcionario : funcionarios) {
            System.out.println("Nome: " + funcionario.getNome());
            System.out.println("Matrícula: " + funcionario.getMatricula());
            System.out.println("Setor: " + funcionario.getSetor());
        }
    }
}