package eda;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class PriorityQueueImpl<E> implements Iterable<E> {
    
    // --- CLASE INTERNA ---
    // Agrupa el dato del usuario con su prioridad entera
    private static class ElementoPrioridad<E> {
        E data; 
        int prioridad;
        
        ElementoPrioridad(E data, int prioridad) { 
            this.data = data; 
            this.prioridad = prioridad; 
        }
    }

    private ElementoPrioridad<E>[] array;
    private int size;

    @SuppressWarnings("unchecked")
    public PriorityQueueImpl() {
        array = (ElementoPrioridad<E>[]) new ElementoPrioridad[10];
        size = 0;
    }

    private void expandCapacity() {
        @SuppressWarnings("unchecked")
        ElementoPrioridad<E>[] newArray = (ElementoPrioridad<E>[]) new ElementoPrioridad[array.length * 2];
        System.arraycopy(array, 0, newArray, 0, size);
        array = newArray;
    }

    // ENQUEUE: En esta implementación, simplemente metemos el dato al final del array (muy rápido)
    public void enqueue(E data, int prioridad) {
        if (size == array.length) expandCapacity();
        array[size] = new ElementoPrioridad<>(data, prioridad);
        size++; // Sumamos uno al tamaño
    }

    // DEQUEUE: Busca al paciente más grave (mayor prioridad), lo atiende y lo borra
    public E dequeue() {
        if (size == 0) throw new NoSuchElementException("Cola de prioridad vacía");
        
        int maxIndex = 0; // Suponemos de inicio que el más prioritario es el primero
        
        // Recorremos el array buscando a alguien con una prioridad MAYOR
        for (int i = 1; i < size; i++) {
            if (array[i].prioridad > array[maxIndex].prioridad) {
                maxIndex = i; // Guardamos el índice del nuevo ganador
            }
        }
        
        E data = array[maxIndex].data; // Rescatamos el dato del ganador
        
        // Como hemos sacado a alguien de en medio, tapamos el hueco desplazando
        // los que estaban detrás de él hacia la izquierda
        for (int i = maxIndex; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        
        size--; // Reducimos el tamaño
        array[size] = null; // Limpieza de la última posición
        
        return data; // Devolvemos el dato más prioritario
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int current = 0;
            @Override public boolean hasNext() { return current < size; }
            @Override public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                return array[current++].data; // Solo devolvemos el dato, no su nivel de prioridad
            }
        };
    }
}