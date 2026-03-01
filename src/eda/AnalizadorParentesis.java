package eda;

public class AnalizadorParentesis {
    
    // Método estático: comprueba si la cadena tiene los símbolos bien cerrados
    public static boolean estanEquilibrados(String cadena) {
        
        // Instanciamos la pila LIFO que creamos en el Archivo 6
        StackImpl<Character> pila = new StackImpl<>();
        
        // Recorremos la cadena letra a letra
        for (int i = 0; i < cadena.length(); i++) {
            char c = cadena.charAt(i);
            
            // 1. Si es un símbolo de APERTURA, lo metemos en la pila
            if (c == '(' || c == '{' || c == '[') {
                pila.push(c);
            } 
            // 2. Si es un símbolo de CIERRE, hay que comprobar
            else if (c == ')' || c == '}' || c == ']') {
                
                // Si la pila está vacía, hay un cierre sin su apertura correspondiente -> Mal
                if (pila.isEmpty()) return false;
                
                // Sacamos el último símbolo que abrimos (estará en la cima de la pila)
                char top = pila.pop();
                
                // Comprobamos si el de cierre NO coincide con el de apertura que sacamos
                if ((c == ')' && top != '(') || 
                    (c == '}' && top != '{') || 
                    (c == ']' && top != '[')) {
                    return false; // No hacen pareja correcta (Ej: abro '[' pero cierro '}')
                }
            }
        }
        
        // 3. Al terminar de leer toda la cadena, la pila DEBE estar vacía.
        // Si no lo está, significa que se quedó algo abierto sin cerrar.
        return pila.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("PRUEBAS DE PARÉNTESIS EQUILIBRADOS:");
        
        // Pruebas que deberían dar TRUE
        System.out.println("\nEjemplos equilibrados:");
        System.out.println("()()() -> " + estanEquilibrados("()()()"));
        System.out.println("(((()))) -> " + estanEquilibrados("(((())))"));
        System.out.println("({()[{}]}) -> " + estanEquilibrados("({()[{}]})")); // Equilibrado mixto

        // Pruebas que deberían dar FALSE
        System.out.println("\nEjemplos NO equilibrados:");
        System.out.println("((((((()) -> " + estanEquilibrados("((((((())")); // Sobran aperturas
        System.out.println("()) -> " + estanEquilibrados("())")); // Sobran cierres
        System.out.println("({)} -> " + estanEquilibrados("({)}")); // Mal anidados
    }
}