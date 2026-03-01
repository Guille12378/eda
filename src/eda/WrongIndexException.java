package eda;

// Heredamos de RuntimeException para no tener que estar obligados a usar try-catch en todas partes
public class WrongIndexException extends RuntimeException {
    
    // Constructor que recibe el mensaje de error que queremos mostrar
    public WrongIndexException(String message) {
        super(message); // Le pasamos el mensaje a la clase padre (RuntimeException)
    }
}