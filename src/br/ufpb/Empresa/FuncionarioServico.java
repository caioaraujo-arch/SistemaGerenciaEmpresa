package br.ufpb.Empresa;
import java.util.ArrayList;
public class FuncionarioServico {


    private ArrayList<Funcionario> funcionarios = new ArrayList<>();

    public void cadastrarFuncionario(String nome, String matricula, String setor) {

        Funcionario novo = new Funcionario(nome, matricula, setor);

        if (funcionarios.contains(novo)) {
            System.out.println("Matricula ja cadastrada.");
            return;
        }

        funcionarios.add(novo);
        System.out.println("Funcionario cadastrado.");
    }

    public Funcionario pesquisarFuncionario(String matricula) {

        for (Funcionario f : funcionarios) {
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

        for (Funcionario f : funcionarios) {
            System.out.println("Nome: " + f.getNome());
            System.out.println("Matricula: " + f.getMatricula());
            System.out.println("Setor: " + f.getSetor());
        }
    }
}
