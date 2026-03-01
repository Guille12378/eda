package eda;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class HashTable<K, V> implements Dictionary<K, V> { // [cite: 63]

    // --- CLASE INTERNA: NODO DE LA CUBETA ---
    // Representa cada eslabón de la lista enlazada en caso de colisiones.
    // Oculta (private static) para mejorar la encapsulación[cite: 65, 67].
    private static class TableEntry<K, V> {
        K key;
        V value;
        TableEntry<K, V> next; // Puntero al siguiente elemento en la misma cubeta

        public TableEntry(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

    private TableEntry<K, V>[] table; // El array principal de cubetas
    private int size; // Total de parejas clave-valor guardadas
    private static final double MAX_LOAD_FACTOR = 0.75; // El factor de carga máximo permitido [cite: 77]

    // Constructor por defecto: inicializa con 16 cubetas [cite: 73]
    public HashTable() {
        this(16);
    }

    // Constructor que permite elegir el número de cubetas inicial [cite: 73]
    @SuppressWarnings("unchecked")
    public HashTable(int initialCapacity) {
        table = new TableEntry[initialCapacity];
        size = 0;
    }

    // --- FUNCIÓN HASH ---
    // Transforma la clave (K) en un número entero que sirve como índice del array[cite: 69, 70].
    private int hash(K key) {
        return Math.abs(key.hashCode()) % table.length;
    }

    // --- REHASH (CRECIMIENTO DINÁMICO) ---
    // Cuando la tabla se llena demasiado (factor de carga > 0.75)[cite: 77], hay muchas colisiones.
    // Esto crea una tabla el doble de grande y recoloca todo[cite: 74, 75].
    @SuppressWarnings("unchecked")
    private void rehash() {
        TableEntry<K, V>[] oldTable = table;
        table = new TableEntry[oldTable.length * 2]; // Multiplicamos por dos [cite: 74]
        size = 0;

        // Recolocamos todos los elementos de la tabla vieja en la nueva [cite: 75]
        for (TableEntry<K, V> entry : oldTable) {
            while (entry != null) {
                this.put(entry.key, entry.value);
                entry = entry.next;
            }
        }
    }

    @Override
    public V put(K key, V value) {
        // Si al insertar este elemento superamos el límite de 0.75, ampliamos la tabla [cite: 77]
        if ((double) (size + 1) / table.length > MAX_LOAD_FACTOR) {
            rehash();
        }

        int index = hash(key); // Calculamos en qué cubeta cae [cite: 69, 70]
        TableEntry<K, V> current = table[index];

        // Recorremos la cubeta a ver si la clave ya existe [cite: 71]
        while (current != null) {
            if (current.key.equals(key)) {
                V oldValue = current.value;
                current.value = value; // Si existe, sustituimos el valor [cite: 76]
                return oldValue;
            }
            current = current.next;
        }

        // Si la clave no existía, insertamos un nuevo nodo al PRINCIPIO de esa cubeta [cite: 72]
        TableEntry<K, V> newEntry = new TableEntry<>(key, value);
        newEntry.next = table[index];
        table[index] = newEntry;
        size++;

        return null; // Operación de coste constante O(1) en promedio [cite: 68]
    }

    @Override
    public V get(K key) {
        int index = hash(key);
        TableEntry<K, V> current = table[index]; // Accedemos a su cubeta directa [cite: 70]
        
        while (current != null) {
            if (current.key.equals(key)) return current.value; // ¡Encontrado!
            current = current.next;
        }
        return null;
    }

    @Override
    public V remove(K key) {
        int index = hash(key);
        TableEntry<K, V> current = table[index];
        TableEntry<K, V> prev = null;

        while (current != null) {
            if (current.key.equals(key)) {
                // Si es el primero de la cubeta
                if (prev == null) table[index] = current.next;
                // Si está en medio, nos lo saltamos
                else prev.next = current.next;
                
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    @Override
    public boolean contains(K key) { return get(key) != null; }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    @SuppressWarnings("unchecked")
    public void clear() {
        table = new TableEntry[table.length];
        size = 0;
    }

    // Imprime la estructura de la tabla por pantalla, tal como pide el enunciado [cite: 76]
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < table.length; i++) {
            sb.append("[").append(i).append("] -> ");
            TableEntry<K, V> current = table[i];
            while (current != null) {
                sb.append("(").append(current.key).append(", ").append(current.value).append(") -> ");
                current = current.next;
            }
            sb.append("null\n");
        }
        return sb.toString();
    }

    @Override
    public Iterator<K> iterator() { return new CIterator(); }

    // --- ITERADOR ---
    // Clase interna para recorrer solo las CLAVES[cite: 66, 67].
    private class CIterator implements Iterator<K> {
        private int currentBucket = 0;
        private TableEntry<K, V> currentEntry = null;
        private int iteratedCount = 0;

        public CIterator() { advanceToNextValidEntry(); }

        private void advanceToNextValidEntry() {
            if (currentEntry != null && currentEntry.next != null) {
                currentEntry = currentEntry.next;
                return;
            }
            currentBucket++;
            // Saltamos las cubetas que estén vacías
            while (currentBucket < table.length && table[currentBucket] == null) {
                currentBucket++;
            }
            if (currentBucket < table.length) currentEntry = table[currentBucket];
            else currentEntry = null;
        }

        @Override
        public boolean hasNext() { return iteratedCount < size; }

        @Override
        public K next() {
            if (!hasNext()) throw new NoSuchElementException();
            if (currentEntry == null && iteratedCount == 0) { 
                 while (currentBucket < table.length && table[currentBucket] == null) currentBucket++;
                currentEntry = table[currentBucket];
            }
            
            K keyToReturn = currentEntry.key;
            advanceToNextValidEntry();
            iteratedCount++;
            return keyToReturn;
        }
    }
}