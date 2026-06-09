/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espoch.stack;

/**
 *
 * @author Sebas
 */
public class Pila {

    private Nodo cima;
    private int tamaño;

    public Pila() {
        this.cima = null;
        this.tamaño = 0;
    }

    public void Push(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.siguiente = cima;
        cima = nuevoNodo;
        tamaño++;

    }

    public int pop() {
        int dato = cima.getDato();
        cima = cima.siguiente;
        tamaño--;
        return dato;
    }

    public int peek() {

        return cima.getDato();

    }

    public boolean isEmpty() {
        //isEmpty mostrar un verdadero falso
        return cima == null;//
    }

    public void mostrarElementos() {
        Nodo actual = cima;
        System.out.println("Elementos de la pila: ");
        while (actual != null) {
            System.out.println(actual.getDato());
            actual = actual.siguiente;
        }
    }
}
