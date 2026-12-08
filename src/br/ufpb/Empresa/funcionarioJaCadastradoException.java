package br.ufpb.Empresa;

public class funcionarioJaCadastradoException extends Exception {
    public funcionarioJaCadastradoException() {
        super("O Funcionário já está cadastrado no sistema.");
    }
    public funcionarioJaCadastradoException(String mensagem) {
        super(mensagem);
    }
}