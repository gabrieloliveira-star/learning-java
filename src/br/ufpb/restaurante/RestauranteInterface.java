package br.ufpb.restaurante;
import java.io.IOException;
import java.util.List;

public interface RestauranteInterface {
    void createOrder(Pedido order) throws PedidoJaExisteException;
    Pedido searchOrder(String code) throws PedidoInexistenteException;
    List<Pedido> searchOrderByClient(String clientName);
    List<Pedido> listAllOrders();
    void removeOrder(String code) throws PedidoInexistenteException;
    void saveData() throws IOException;
    void recoverData() throws IOException;
}