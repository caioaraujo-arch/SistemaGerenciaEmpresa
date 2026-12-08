package br.ufpb.Empresa;

import java.io.IOException;
import java.util.ArrayList;

public class FuncionarioServico implements InterfaceEmp {

    private ArrayList<Funcionarios> funcionarios = new ArrayList<>();
    private ArquivoDados arquivo = new ArquivoDados("funcionarios.txt");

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
    public void definirEscala(String matricula, Escala escala)
            throws FuncionarioInexistenteException {

        Funcionarios funcionario = pesquisarFuncionario(matricula);
        funcionario.setEscala(escala);
    }

    @Override
    public ArrayList<Funcionarios> consultarFuncionariosPorDia(String dia) {

        ArrayList<Funcionarios> resultado = new ArrayList<>();

        for (Funcionarios funcionario : funcionarios) {

            if (funcionario.getEscala() != null &&
                    funcionario.getEscala().getDiasTrabalho().contains(dia)) {

                resultado.add(funcionario);
            }
        }

        return resultado;
    }

    @Override
    public ArrayList<Funcionarios> consultarFuncionariosPorSetor(String setor) {

        ArrayList<Funcionarios> resultado = new ArrayList<>();

        for (Funcionarios funcionario : funcionarios) {
            if (funcionario.getSetor().equalsIgnoreCase(setor)) {
                resultado.add(funcionario);
            }
        }

        return resultado;
    }

    public void salvarDados() throws IOException {
        arquivo.salvar(funcionarios);
    }

    public void carregarDados() throws IOException {
        funcionarios = arquivo.carregar();
    }
}