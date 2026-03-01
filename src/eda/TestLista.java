package eda;

public class TestLista {
    public static void main(String[] args) {
        System.out.println("--- INICIANDO PRUEBAS DE LA LISTA CON DUMMY NODE ---");
        
        // 1. Creamos una lista genérica de tipo String
        ListImpl<String> miLista = new ListImpl<>();
        
        // 2. Probamos a insertar elementos
        // Gracias al Dummy Node, insertar en la posición 0 usa exactamente el mismo 
        // código interno que insertar al final o en medio.
        miLista.insert(0, "Manzana");
        miLista.insert(1, "Naranja");
        miLista.insert(2, "Plátano");
        miLista.insert(1, "Pera"); // Insertamos en medio. Orden esperado: Manzana, Pera, Naranja, Plátano

        // 3. Probamos el tamaño
        System.out.println("Tamaño de la lista: " + miLista.size()); // Debería ser 4

        // 4. Probamos el iterador (bucle for-each)
        System.out.println("\nContenido de la lista (usando for-each):");
        for (String fruta : miLista) {
            System.out.println("- " + fruta);
        }

        // 5. Probamos a buscar un elemento
        System.out.println("\nBuscando 'Naranja': Posición " + miLista.search("Naranja")); // Debería ser 2
        System.out.println("Buscando 'Kiwi': Posición " + miLista.search("Kiwi")); // Debería ser -1 (no existe)

        // 6. Probamos a borrar elementos
        System.out.println("\nBorrando el elemento en la posición 0 (Manzana)...");
        miLista.delete(0); // Nuevamente, el Dummy Node hace que esto sea muy seguro
        
        System.out.println("Nuevo elemento en la posición 0: " + miLista.get(0)); // Debería ser Pera
        System.out.println("Nuevo tamaño: " + miLista.size()); // Debería ser 3
        
        // 7. Probamos la excepción de índice incorrecto
        try {
            System.out.println("\nIntentando acceder a la posición 10...");
            miLista.get(10);
        } catch (WrongIndexException e) {
            System.out.println("Excepción capturada correctamente: " + e.getMessage());
        }
    }
}