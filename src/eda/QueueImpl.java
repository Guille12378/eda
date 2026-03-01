package eda;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class QueueImpl<E> implements Iterable<E> {
    
    private E[] array;
    private int front; // Índice del primer elemento de la cola (por donde salen)
    private int rear;  // Índice de la primera posición libre (por donde entran)
    private int size;  // Contador de elementos

    @SuppressWarnings("unchecked")
    public QueueImpl() {
        array = (E[]) new Object[10];
        front = 0;
        rear = 0;
        size = 0;
    }

    // Crecer dinámicamente es más complejo en un array circular
    private void expandCapacity() {
        @SuppressWarnings("unchecked")
        E[] newArray = (E[]) new Object[array.length * 2];
        
        // No podemos usar arraycopy normal. Tenemos que "desenrollar" la cola
        // copiando desde 'front' y calculando la posición con el módulo
        for (int i = 0; i < size; i++) {
            newArray[i] = array[(front + i) % array.length];
        }
        array = newArray;
        front = 0; // Ahora el frente vuelve a ser 0 en el nuevo array grande
        rear = size; // El final es justo después del último elemento
    }

    // ENQUEUE: Pone a alguien a la cola (por el final)
    public void enqueue(E data) {
        if (size == array.length) expandCapacity();
        array[rear] = data; // Ponemos el dato al final
        
        // Avanzamos el final de forma circular. Si llega al tope del array, vuelve a 0
        rear = (rear + 1) % array.length; 
        size++;
    }

    // DEQUEUE: Atiende al primero de la cola y lo saca
    public E dequeue() {
        if (isEmpty()) throw new NoSuchElementException("La cola está vacía");
        E data = array[front]; // Rescatamos el dato del frente
        array[front] = null; // Limpieza
        
        // Avanzamos el frente de forma circular
        front = (front + 1) % array.length;
        size--;
        return data;
    }

    public boolean isEmpty() { 
        return size == 0; 
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int count = 0; // Cuántos hemos iterado
            private int current = front; // Índice actual (circular)
            
            @Override public boolean hasNext() { 
                return count < size; 
            }
            
            @Override public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                E data = array[current];
                current = (current + 1) % array.length; // Avanzamos de forma circular
                count++;
                return data;
            }
        };
    }
}