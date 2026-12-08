package br.ufpb.Empresa;

import java.util.ArrayList;

public interface InterfaceEmp {

    void cadastrarFuncionario(String nome, String matricula, String setor)
            throws FuncionarioJaCadastradoException;

    Funcionarios pesquisarFuncionario(String matricula)
            throws FuncionarioInexistenteException;

    void removerFuncionario(String matricula)
            throws FuncionarioInexistenteException;

    ArrayList<Funcionarios> listarFuncionarios();
}