package eda;

import java.util.Iterator;

// La interfaz extiende de Iterable<K> para poder recorrer TODAS LAS CLAVES con un for-each[cite: 34, 45].
public interface Dictionary<K, V> extends Iterable<K> {
    
    // Inserta un nuevo par clave-valor. Si la clave ya existía, sustituye su valor antiguo[cite: 27, 37, 76].
    V put(K key, V value);
    
    // Devuelve el valor asociado a la clave. Si la clave no existe, devuelve null[cite: 28, 38].
    V get(K key);
    
    // Elimina la pareja entera (clave y valor) buscando por la clave[cite: 29, 39].
    V remove(K key);
    
    // Comprueba si una clave concreta está guardada en el diccionario[cite: 30, 40].
    boolean contains(K key);
    
    // Devuelve la cantidad de parejas clave-valor guardadas.
    int size(); // [cite: 41]
    
    // Nos dice si el diccionario está totalmente vacío[cite: 31, 42].
    boolean isEmpty();
    
    // Borra de golpe todos los datos del diccionario[cite: 32, 43].
    void clear();
    
    // Devuelve un iterador para ir pidiendo las claves una a una[cite: 44].
    Iterator<K> iterator();
}