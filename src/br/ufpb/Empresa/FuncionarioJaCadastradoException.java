package br.ufpb.Empresa;

public class FuncionarioJaCadastradoException extends Exception {
    public FuncionarioJaCadastradoException() {
        super("O funcionário já está cadastrado no sistema.");
    }

    public FuncionarioJaCadastradoException(String mensagem) {
        super(mensagem);
    }
}