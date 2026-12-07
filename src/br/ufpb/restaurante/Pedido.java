package br.ufpb.restaurante;

import java.util.Objects;

public class Pedido {
    private String code;
    private String clientName;
    private String menuItem;
    private int quantity;
    private double itemPrice;

    public Pedido(String code, String clientName, String menuItem, int quantity, double itemPrice){
        this.code = code;
        this.clientName = clientName;
        this.menuItem = menuItem;
        this.quantity = quantity;
        this.itemPrice = itemPrice;
    }
    //gets e sets
    public String getCode(){
        return code;
    }
    public void setCode(String code){
        this.code = code;
    }
    public String getClientName(){
        return clientName;
    }
    public void setClientName(String clientName){
        this.clientName = clientName;
    }
    public String getMenuItem(){
        return menuItem;
    }
    public void setMenuItem(String menuItem){
        this.menuItem = menuItem;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    public double getItemPrice(){
        return itemPrice;
    }
    public void setItemPrice(double itemPrice){
        this.itemPrice = itemPrice;
    }
    //outros
    public double orderValue(){
        return this.quantity * this.itemPrice;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Pedido pedido = (Pedido) o;
        return Objects.equals(code, pedido.code);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(code);
    }
    @Override
    public String toString() {
        return "Pedido [Código: " + code + " | Cliente: " + clientName + " | Item: " + menuItem + " | Quantidade: " + quantity + " | Unitário: R$ "
                + String.format("%.2f", itemPrice) + " | Total: R$ " + String.format("%.2f", orderValue()) + "]";
    }
}
