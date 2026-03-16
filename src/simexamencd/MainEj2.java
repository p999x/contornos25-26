/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simexamencd;

/**
 *
 * @author israelpl
 */
public class MainEj2 {
    public static void main(String[] args) {
        PedidoCliente p = new PedidoCliente("Ana Garcia", 100.0, 2);
        System.out.println("Total a pagar: " + p.calculaTotal() + " €");
        p.muestra();
        p.setCantidad(5);
        System.out.println("Cantidad actualizada a: " + p.getCantidad());
    }
}

