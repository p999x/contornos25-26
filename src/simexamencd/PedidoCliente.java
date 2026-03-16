/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simexamencd;

/**
 *
 * @author israelpl
 */
public class PedidoCliente {
    // Clase para gestionar los pedidos de los clientes y calcular sus importes
    public static final double IVA = 0.21;
    private String cliente;
    private double importeBase;
    private int cantidad;

    public PedidoCliente (String c, double i, int ca) {
        cliente = c;
        importeBase = i;
        cantidad = ca;
    }

    public double calculaTotal() {
        double iva = this.importeBase * IVA;
        return this.importeBase + iva;
    }

    public void muestra() {
        System.out.println("Cliente: " + cliente + " Total: " + this.calculaTotal());
    }


    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getImporteBase() {
        return importeBase;
    }

    public void setImporteBase(double importeBase) {
        this.importeBase = importeBase;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}