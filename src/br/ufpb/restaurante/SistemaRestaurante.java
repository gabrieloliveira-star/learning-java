package br.ufpb.restaurante;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SistemaRestaurante implements RestauranteInterface {

    private List<Pedido> orders;
    private GravarRecuperarDados recorder;
    private String archiveName = "pedidos.txt";

    public SistemaRestaurante() {
        this.orders = new ArrayList<>();
        this.recorder = new GravarRecuperarDados();
    }
    @Override
    public void createOrder(Pedido order) throws PedidoJaExisteException {
        if (this.orders.contains(order)) {
            throw new PedidoJaExisteException("Já existe um pedido cadastrado com o código " + order.getCode());
        } else {
            this.orders.add(order);
        }
    }

    @Override
    public Pedido searchOrder(String code) throws PedidoInexistenteException {
        for (Pedido p : this.orders) {
            if (p.getCode().equals(code)) {
                return p;
            }
        }
        throw new PedidoInexistenteException("Não existe pedido com o código " + code);
    }

    @Override
    public List<Pedido> searchOrderByClient(String nomeCliente) {
        List<Pedido> found = new ArrayList<>();
        for (Pedido p : this.orders) {
            if (p.getClientName().equalsIgnoreCase(nomeCliente)) {
                found.add(p);
            }
        }
        return found;
    }
    @Override
    public List<Pedido> listAllOrders() {
        return this.orders;
    }

    @Override
    public void removeOrder(String code) throws PedidoInexistenteException {
        for (Pedido p : this.orders) {
            if (p.getCode().equals(code)) {
                this.orders.remove(p);
                return;
            }
        }
        throw new PedidoInexistenteException("Não foi possível remover. Pedido não encontrado: " + code);
    }

    @Override
    public void saveData() throws IOException {
        List<String> lines = new ArrayList<>();
        for (Pedido p : this.orders) {
            String linha = p.getCode() + ";" + p.getClientName() + ";" + p.getMenuItem() + ";" + p.getQuantity() + ";" + p.getItemPrice();
            lines.add(linha);
        }
        this.recorder.archiveTextWritter(lines, this.archiveName);
    }

    @Override
    public void recoverData() throws IOException {
        List<String> lines = this.recorder.archiveTextReader(this.archiveName);
        this.orders.clear();
        for (String line : lines) {
            if (!line.trim().isEmpty()) {
                String[] data = line.split(";");
                String code = data[0];
                String clientName = data[1];
                String menuItem = data[2];
                int quantity = Integer.parseInt(data[3]);
                double itemPrice = Double.parseDouble(data[4]);

                Pedido p = new Pedido(code, clientName, menuItem, quantity, itemPrice);
                this.orders.add(p);
            }
        }
    }

}