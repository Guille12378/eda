package eda;

import java.util.Iterator;

// <E> significa que es una lista Genérica: puede guardar Strings, Integers, u objetos personalizados
public interface List<E> extends Iterable<E> { 
    
    // Inserta un dato en la posición 'pos'. Puede lanzar nuestra excepción si 'pos' es inválida.
    void insert(int pos, E data) throws WrongIndexException; 
    
    // Elimina el dato que esté en la posición 'pos'.
    void delete(int pos) throws WrongIndexException;
    
    // Devuelve el dato guardado en la posición 'pos', sin borrarlo.
    E get(int pos) throws WrongIndexException;
    
    // Busca un dato y devuelve en qué posición está. Si no lo encuentra, devolverá -1.
    int search(E data);
    
    // Devuelve un iterador para poder usar la lista en un bucle for-each.
    Iterator<E> iterator();
    
    // Devuelve la cantidad de elementos reales que hay guardados en la lista.
    int size(); 
}