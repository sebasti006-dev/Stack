/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package ec.edu.espoch.stack;

/**
 *
 * @author Sebas
 */
public class Stack {

    public static void main(String[] args) {
        Pila pila = new Pila();
        pila.Push(7);
        pila.Push(6);
        pila.Push(5);
        pila.Push(4);
        pila.mostrarElementos();
        pila.pop();
        pila.mostrarElementos();
        pila.pop();
        pila.mostrarElementos();
        
    }
}
