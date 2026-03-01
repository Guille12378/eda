package eda;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class ListImpl<E> implements List<E> {
    
    // --- CLASE INTERNA PARA EL NODO ---
    // Es estática porque un Nodo no necesita acceder a los métodos de la Lista.
    // Encapsulamos esta clase para que nadie desde fuera pueda manipular los enlaces[cite: 134].
    private static class Node<E> {
        E data; // El dato que guardamos
        Node<E> next; // El puntero al siguiente nodo de la cadena
        
        Node(E data) { 
            this.data = data; 
            this.next = null; 
        }
    }

    private Node<E> head; // Referencia al primer nodo (que SIEMPRE será el Dummy Node)
    private int size; // Contador de cuántos elementos REALES hay en la lista

    public ListImpl() {
        // Al crear la lista, inicializamos el 'head' con un nodo vacío (el Dummy Node)
        this.head = new Node<>(null); 
        this.size = 0; // El tamaño es 0 porque el Dummy Node no cuenta como elemento
    }

    @Override
    public void insert(int pos, E data) throws WrongIndexException {
        // Verificamos que la posición sea válida (entre 0 y el tamaño actual)
        if (pos < 0 || pos > size) {
            throw new WrongIndexException("Posición de inserción no válida: " + pos);
        }
        
        // Empezamos a buscar SIEMPRE desde el Dummy Node
        Node<E> current = head; 
        
        // Avanzamos hasta situarnos justo en el nodo ANTERIOR a donde queremos insertar
        for (int i = 0; i < pos; i++) {
            current = current.next;
        }
        
        // Creamos el nuevo nodo y "enganchamos" los enlaces
        Node<E> newNode = new Node<>(data);
        newNode.next = current.next; // El nuevo apunta al que antes ocupaba su lugar
        current.next = newNode;      // El anterior ahora apunta al nuevo
        
        size++; // Aumentamos el contador de elementos
    }

    @Override
    public void delete(int pos) throws WrongIndexException {
        // Verificamos que la posición sea válida
        if (pos < 0 || pos >= size) {
            throw new WrongIndexException("Posición de borrado no válida: " + pos);
        }
        
        // Empezamos a buscar SIEMPRE desde el Dummy Node
        Node<E> current = head;
        
        // Avanzamos hasta situarnos justo en el nodo ANTERIOR al que queremos borrar
        for (int i = 0; i < pos; i++) {
            current = current.next;
        }
        
        // Para borrar, simplemente "nos saltamos" el nodo, haciendo que el anterior apunte al siguiente del borrado
        current.next = current.next.next; 
        
        size--; // Reducimos el contador
    }

    @Override
    public E get(int pos) throws WrongIndexException {
        if (pos < 0 || pos >= size) {
            throw new WrongIndexException("Posición de lectura no válida: " + pos);
        }
        
        // Para leer, ignoramos el Dummy Node y empezamos a buscar desde el primer elemento real (head.next)
        Node<E> current = head.next;
        
        // Avanzamos hasta la posición deseada
        for (int i = 0; i < pos; i++) {
            current = current.next;
        }
        return current.data; // Devolvemos el dato encontrado
    }

    @Override
    public int search(E data) {
        // Ignoramos el Dummy Node
        Node<E> current = head.next; 
        int pos = 0;
        
        // Recorremos la lista entera hasta encontrar el dato o llegar al final (null)
        while (current != null) {
            // Usamos .equals() para comparar objetos correctamente
            if (current.data.equals(data)) {
                return pos; // Encontrado, devolvemos su posición
            }
            current = current.next;
            pos++;
        }
        return -1; // Si termina el bucle y no lo ha encontrado, devolvemos -1
    }

    @Override
    public int size() { 
        return size; 
    }

    @Override
    public Iterator<E> iterator() { 
        return new CIterator(); // Devuelve nuestro iterador personalizado
    }

    // --- CLASE INTERNA PARA EL ITERADOR ---
    // Nos permite usar el bucle for-each [cite: 133, 134]
    private class CIterator implements Iterator<E> {
        // Empezamos en el primer elemento REAL (ignorando el Dummy Node)
        private Node<E> current = head.next; 

        @Override
        public boolean hasNext() { 
            return current != null; // Hay siguiente si el nodo actual no es null
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No hay más elementos para iterar");
            }
            E data = current.data; // Guardamos el dato actual
            current = current.next; // Avanzamos al siguiente nodo
            return data; // Devolvemos el dato guardado
        }
    }
}