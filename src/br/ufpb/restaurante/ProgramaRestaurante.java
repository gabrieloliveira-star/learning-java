package br.ufpb.restaurante;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class ProgramaRestaurante {

    public static void main(String[] args) {
        Scanner reader = new Scanner(System.in);
        RestauranteInterface system = new SistemaRestaurante();

        try {
            system.recoverData();
            System.out.println("Dados carregados com sucesso!");
        } catch (IOException e) {
            System.out.println("Nenhum arquivo anterior encontrado. Iniciando lista vazia.");
        }

        boolean pass = true;

        while (pass) {
            System.out.println("\n===== SISTEMA DE PEDIDOS DO RESTAURANTE =====");
            System.out.println("1 - Cadastrar pedido");
            System.out.println("2 - Pesquisar pedido por código");
            System.out.println("3 - Pesquisar pedidos por cliente");
            System.out.println("4 - Listar todos os pedidos");
            System.out.println("5 - Remover pedido");
            System.out.println("6 - Salvar dados");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");
            String option = reader.nextLine();

            if (option.equals("1")) {
                try {
                    System.out.print("Código do pedido: ");
                    String code = reader.nextLine();
                    System.out.print("Nome do cliente: ");
                    String clientName = reader.nextLine();
                    System.out.print("Item do cardápio: ");
                    String item = reader.nextLine();
                    System.out.print("Quantidade: ");
                    int quantity = Integer.parseInt(reader.nextLine());
                    System.out.print("Valor unitário (ex: 25.50): ");
                    double value = Double.parseDouble(reader.nextLine().replace(",", "."));

                    Pedido p = new Pedido(code, clientName, item, quantity, value);
                    system.createOrder(p);
                    System.out.println("Pedido cadastrado com sucesso!");
                } catch (PedidoJaExisteException e) {
                    System.out.println("Erro: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Erro: Digite apenas números válidos para quantidade e valor.");
                }

            } else if (option.equals("2")) {
                System.out.print("Digite o código do pedido: ");
                String code = reader.nextLine();
                try {
                    Pedido found = system.searchOrder(code);
                    System.out.println("Pedido encontrado:");
                    System.out.println(found);
                } catch (PedidoInexistenteException e) {
                    System.out.println("Erro: " + e.getMessage());
                }

            } else if (option.equals("3")) {
                System.out.print("Digite o nome do cliente: ");
                String name = reader.nextLine();
                List<Pedido> clientList = system.searchOrderByClient(name);
                if (clientList.isEmpty()) {
                    System.out.println("Nenhum pedido encontrado para esse cliente.");
                } else {
                    for (Pedido p : clientList) {
                        System.out.println(p);
                    }
                }

            } else if (option.equals("4")) {
                List<Pedido> all = system.listAllOrders();
                if (all.isEmpty()) {
                    System.out.println("Não há pedidos cadastrados.");
                } else {
                    for (Pedido p : all) {
                        System.out.println(p);
                    }
                }

            } else if (option.equals("5")) {
                System.out.print("Digite o código do pedido para remover: ");
                String codigo = reader.nextLine();
                try {
                    system.removeOrder(codigo);
                    System.out.println("Pedido removido com sucesso!");
                } catch (PedidoInexistenteException e) {
                    System.out.println("Erro: " + e.getMessage());
                }

            } else if (option.equals("6")) {
                try {
                    system.saveData();
                    System.out.println("Dados salvos no arquivo pedidos.txt!");
                } catch (IOException e) {
                    System.out.println("Erro ao salvar dados: " + e.getMessage());
                }

            } else if (option.equals("7")) {
                try {
                    system.saveData();
                    System.out.println("Dados salvos. Encerrando o sistema...");
                } catch (IOException e) {
                    System.out.println("Erro ao salvar antes de sair: " + e.getMessage());
                }
                pass = false;

            } else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }

        reader.close();
    }
}