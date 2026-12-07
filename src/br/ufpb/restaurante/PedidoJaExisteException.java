package br.ufpb.restaurante;

public class PedidoJaExisteException extends Exception {

    public PedidoJaExisteException(String mensagem) {
        super(mensagem);
    }
}