package eda;

public class TestTabla {
    public static void main(String[] args) { // [cite: 79]
        // Capacidad inicial pequeña (4) para obligar a que haga "rehash" al insertar más de 3 elementos [cite: 73]
        HashTable<String, Integer> inventario = new HashTable<>(4);
        
        inventario.put("Manzanas", 50);
        inventario.put("Peras", 30);
        inventario.put("Plátanos", 20);
        inventario.put("Naranjas", 40); // ¡Aquí se multiplica por 2 el tamaño interno! [cite: 74, 77]

        System.out.println("Estructura interna (toString):");
        System.out.println(inventario.toString()); // [cite: 76]
        
        System.out.println("Cantidad de Naranjas: " + inventario.get("Naranjas"));
        
        inventario.put("Manzanas", 55); // Probamos a sustituir un valor [cite: 76]
        System.out.println("Nueva cantidad de Manzanas: " + inventario.get("Manzanas"));
        
        System.out.println("¿Hay kiwis? " + inventario.contains("Kiwis"));
        
        inventario.remove("Peras");
        System.out.println("Tamaño tras borrar las peras: " + inventario.size());
    }
}