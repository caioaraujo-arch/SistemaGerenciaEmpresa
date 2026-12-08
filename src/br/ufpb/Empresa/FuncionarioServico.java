package br.ufpb.Empresa;
import java.util.ArrayList;
public class FuncionarioServico {


    private ArrayList<Funcionarios> funcionarios = new ArrayList<>();

    public void cadastrarFuncionario(String nome, String matricula, String setor) {

        Funcionarios novo = new Funcionarios(nome, matricula, setor);

        if (funcionarios.contains(novo)) {
            System.out.println("Matricula ja cadastrada.");
            return;
        }

        funcionarios.add(novo);
        System.out.println("Funcionario cadastrado.");
    }

    public Funcionarios pesquisarFuncionario(String matricula) {

        for (Funcionarios f : funcionarios) {
            if (f.getMatricula().equals(matricula)) {
                return f;
            }
        }

        return null;
    }

    public void listarFuncionarios() {

        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionario cadastrado.");
            return;
        }

        for (Funcionarios f : funcionarios) {
            System.out.println("Nome: " + f.getNome());
            System.out.println("Matricula: " + f.getMatricula());
            System.out.println("Setor: " + f.getSetor());
        }
    }
}
