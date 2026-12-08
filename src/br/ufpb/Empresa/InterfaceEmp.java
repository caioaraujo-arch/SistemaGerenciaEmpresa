package br.ufpb.Empresa;
import java.util.ArrayList;

import java.util.List;

public interface InterfaceEmp {
    void cadastrarFuncionario(String nome, String matricula, String setor)
        throws FuncionarioJaCadastradoException;
    void definirEscala(String matricula, Escala escala)
        throws FuncionarioInexistenteException;

    Funcionarios pesquisarFuncionario(String identificador)
            throws FuncionarioInexistenteException;
    ArrayList<Funcionarios> listaFuncionarios();

    ArrayList<Funcionarios> consultarFuncionariosPorDia(String dia);

    ArrayList<Funcionarios> consultarFuncionariosPorSetor(String setor);

    void removerFuncionario(String matricula)
            throws FuncionarioInexistenteException;



    }