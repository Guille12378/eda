package eda;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class StackImpl<E> implements Iterable<E> {
    
    private E[] array;
    private int top; // Índice que apunta a la primera posición LIBRE (donde irá el próximo dato)

    @SuppressWarnings("unchecked")
    public StackImpl() {
        array = (E[]) new Object[10];
        top = 0; // La pila empieza vacía, la posición 0 está libre
    }

    // Método para crecer si se llena (requisito de la tarea)
    private void expandCapacity() {
        @SuppressWarnings("unchecked")
        E[] newArray = (E[]) new Object[array.length * 2];
        System.arraycopy(array, 0, newArray, 0, top);
        array = newArray;
    }

    // PUSH: Inserta un elemento en la cima de la pila
    public void push(E data) {
        if (top == array.length) expandCapacity();
        array[top] = data; // Ponemos el dato en la cima
        top++; // Subimos la cima una posición
    }

    // POP: Saca y devuelve el elemento de la cima de la pila
    public E pop() {
        if (isEmpty()) throw new NoSuchElementException("La pila está vacía");
        top--; // Bajamos la cima a la posición del último dato insertado
        E data = array[top]; // Rescatamos el dato
        array[top] = null; // Lo borramos del array por limpieza
        return data; // Devolvemos el dato
    }

    // Devuelve true si la pila no tiene elementos
    public boolean isEmpty() { 
        return top == 0; 
    }
    
    // Iterador: La pila se suele iterar de "arriba hacia abajo" (LIFO)
    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int current = top - 1; // Empezamos desde el último elemento insertado
            
            @Override public boolean hasNext() { 
                return current >= 0; // Mientras no lleguemos al fondo (índice 0)
            }
            
            @Override public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                return array[current--]; // Devolvemos y restamos 1 al índice
            }
        };
    }
}