package br.ufpb.Empresa;

public class funcionarioInexistenteException extends Exception{
    public funcionarioInexistenteException() {
        super("O funcionário informado não existe no sistema.");
    }
    public funcionarioInexistenteException(String mensagem) {
        super(mensagem);
    }
}