package br.ufpb.Empresa;

import java.util.ArrayList;

public class FuncionarioServico implements InterfaceEmp {

    private ArrayList<Funcionarios> funcionarios = new ArrayList<>();

    @Override
    public void cadastrarFuncionario(String nome, String matricula, String setor)
            throws FuncionarioJaCadastradoException {

        Funcionarios novo = new Funcionarios(nome, matricula, setor);

        if (funcionarios.contains(novo)) {
            throw new FuncionarioJaCadastradoException();
        }

        funcionarios.add(novo);
    }

    @Override
    public Funcionarios pesquisarFuncionario(String matricula)
            throws FuncionarioInexistenteException {

        for (Funcionarios funcionario : funcionarios) {
            if (funcionario.getMatricula().equals(matricula)) {
                return funcionario;
            }
        }

        throw new FuncionarioInexistenteException();
    }

    @Override
    public void removerFuncionario(String matricula)
            throws FuncionarioInexistenteException {

        Funcionarios funcionario = pesquisarFuncionario(matricula);
        funcionarios.remove(funcionario);
    }

    @Override
    public ArrayList<Funcionarios> listarFuncionarios() {
        return new ArrayList<>(funcionarios);
    }
    @Override
    public void setEscala(String matricula, Escala escala) {
        throw FuncionarioInexistenteException{
            Funcionarios fucionario = pesquisarFuncionario(matricula);
            funcionarios.setEscala(escala);
        }
    }
}