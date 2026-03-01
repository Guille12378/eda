package eda;

import java.util.Iterator;
import java.util.NoSuchElementException;

// Implementamos la misma interfaz List<E> de la Práctica 1
public class ArrayListImpl<E> implements List<E> {
    
    private E[] array; // El vector donde guardaremos los datos
    private int size;  // Cuántos datos reales hemos guardado
    private static final int INITIAL_CAPACITY = 10; // Tamaño inicial del vector

    @SuppressWarnings("unchecked")
    public ArrayListImpl() {
        // En Java no se pueden crear arrays genéricos directamente con "new E[]".
        // Se crea un array de Object y se hace un "cast" (conversión) a E[].
        array = (E[]) new Object[INITIAL_CAPACITY];
        size = 0;
    }

    // --- MÉTODO CLAVE PARA LA TAREA WEB ---
    // Este método permite que la estructura crezca cuando no quedan posiciones libres.
    private void expandCapacity() {
        @SuppressWarnings("unchecked")
        // Creamos un nuevo array con el DOBLE de tamaño
        E[] newArray = (E[]) new Object[array.length * 2];
        
        // Copiamos todos los elementos del array viejo al nuevo
        System.arraycopy(array, 0, newArray, 0, size);
        
        // Sustituimos el array viejo por el nuevo
        array = newArray;
    }

    @Override
    public void insert(int pos, E data) throws WrongIndexException {
        if (pos < 0 || pos > size) throw new WrongIndexException("Inválido");
        
        // Si el array está lleno, lo hacemos crecer antes de insertar
        if (size == array.length) expandCapacity();
        
        // Desplazamos los elementos hacia la derecha para hacer hueco en 'pos'
        for (int i = size; i > pos; i--) {
            array[i] = array[i - 1];
        }
        
        array[pos] = data; // Insertamos el dato en el hueco
        size++;
    }

    @Override
    public void delete(int pos) throws WrongIndexException {
        if (pos < 0 || pos >= size) throw new WrongIndexException("Inválido");
        
        // Desplazamos los elementos hacia la izquierda para "tapar" el elemento borrado
        for (int i = pos; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        
        // Ponemos a null la última posición para ayudar al recolector de basura de Java
        array[size - 1] = null;
        size--;
    }

    @Override
    public E get(int pos) throws WrongIndexException {
        if (pos < 0 || pos >= size) throw new WrongIndexException("Inválido");
        return array[pos]; // El acceso es instantáneo
    }

    @Override
    public int search(E data) {
        // Recorremos el array buscando el dato
        for (int i = 0; i < size; i++) {
            if (array[i].equals(data)) return i; // Devuelve la posición si lo encuentra
        }
        return -1;
    }

    @Override
    public int size() { return size; }

    // --- ITERADOR ---
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int current = 0; // Índice por el que vamos iterando
            
            @Override public boolean hasNext() { 
                return current < size; // Hay siguiente si no hemos llegado al final
            }
            
            @Override public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                // Devolvemos el elemento actual y luego sumamos 1 al índice (current++)
                return array[current++]; 
            }
        };
    }
}