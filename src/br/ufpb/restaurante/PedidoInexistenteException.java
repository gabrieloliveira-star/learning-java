package br.ufpb.restaurante;

public class PedidoInexistenteException extends Exception {
    public PedidoInexistenteException(String mensagem) {
        super(mensagem);
    }
}