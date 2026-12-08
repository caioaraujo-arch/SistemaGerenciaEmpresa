package br.ufpb.Empresa;

public class FuncionarioInexistenteException extends Exception {
    public FuncionarioInexistenteException() {
        super("O funcionário informado não existe no sistema.");
    }

    public FuncionarioInexistenteException(String mensagem) {
        super(mensagem);
    }
}