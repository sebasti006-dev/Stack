/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.stack;

/**
 *
 * @author Sebas
 */
public class Nodo {
    //recursibo cuando se llama asi mismo
    int dato;
    Nodo siguiente;

   
    public Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }

    public int getDato() {
        return dato;
    }
    
    
}
