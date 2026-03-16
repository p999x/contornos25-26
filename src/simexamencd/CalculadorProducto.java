/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package simexamencd;

/**
 *
 * @author israelpl
 */
public class CalculadorProducto {
     public static int calcularProducto(int[] numeros) {
        int producto = 1;
        // ERROR: Bucle con off-by-one
        for (int i = 0; i < numeros.length; i++) {
            producto *= numeros[i];
        }
        return producto;
    }

    public static void main(String[] args) {
        int[] miArray = {2, 3, 4};
        int resultado = calcularProducto(miArray);
        // El resultado esperado para 2*3*4 es 24.
        System.out.println("El producto de los elementos es: " + resultado);
    }
}
