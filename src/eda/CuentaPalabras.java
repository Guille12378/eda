package eda;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList; 
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CuentaPalabras {

    public static void main(String[] args) { // [cite: 80]
        // Si pasamos un nombre por consola lo usa, si no usa "texto.txt" por defecto [cite: 80]
        String nombreFichero = (args.length > 0) ? args[0] : "texto.txt";
        
        // Diccionario: Clave = Palabra, Valor = Lista de sus posiciones
        HashTable<String, ArrayList<String>> diccionario = new HashTable<>(128);

        try (BufferedReader br = new BufferedReader(new FileReader(nombreFichero))) {
            String linea;
            int numLinea = 1;

            // Busca palabras ignorando comas y puntos
            Pattern patron = Pattern.compile("\\b[a-zA-ZáéíóúÁÉÍÓÚñÑ0-9]+\\b");

            // Leemos línea a línea, lo que garantiza el coste O(n) respecto al número de palabras [cite: 82]
            while ((linea = br.readLine()) != null) {
                Matcher matcher = patron.matcher(linea);

                while (matcher.find()) {
                    String palabra = matcher.group().toLowerCase(); 
                    int numColumna = matcher.start() + 1; // Columna donde empieza [cite: 84]

                    // Formato pedido para el extra: "(linea:columna)" [cite: 84, 85]
                    String posicion = "(" + numLinea + ":" + numColumna + ")";

                    if (diccionario.contains(palabra)) {
                        // Si ya existe, le añadimos esta nueva posición a su lista
                        diccionario.get(palabra).add(posicion);
                    } else {
                        // Si es nueva, creamos su lista de posiciones
                        ArrayList<String> listaPosiciones = new ArrayList<>();
                        listaPosiciones.add(posicion);
                        diccionario.put(palabra, listaPosiciones);
                    }
                }
                numLinea++;
            }

            System.out.println("Resultados para: " + nombreFichero);
            
            // Recorremos el diccionario para mostrar el resultado final [cite: 81]
            for (String palabra : diccionario) { 
                ArrayList<String> posiciones = diccionario.get(palabra);
                int total = posiciones.size(); // Total de ocurrencias
                
                // Imprimimos imitando el formato del ejemplo: palabra1: [(5:1)] [cite: 84, 85, 87]
                System.out.print(palabra + ": [");
                for (int i = 0; i < posiciones.size(); i++) {
                    System.out.print(posiciones.get(i));
                    if (i < posiciones.size() - 1) System.out.print(", ");
                }
                System.out.println("]");
            }

        } catch (IOException e) {
            System.err.println("No se encontró " + nombreFichero + ". ¡Debes crear el archivo!");
        }
    }
}