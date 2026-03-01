Sin Dummy Node: Insertar o eliminar en la posición 0 es un caso especial. Requiere bloques if-else en el código, ya que la variable head de la lista debe actualizarse para apuntar al nuevo primer nodo, o al segundo si estamos borrando el primero.
Con Dummy Node: El caso especial desaparece. Como siempre existe un nodo anterior (incluso para el elemento en la posición 0, cuyo anterior es el dummy), el bucle de búsqueda y la reasignación de punteros (`current.next = newNode`) es exactamente la misma independientemente de si insertamos al principio, en medio o al final de la lista. Esto resulta en un código más limpio, robusto y fácil de mantener.

---

## 2. Análisis de Complejidades Temporales y Espaciales

A continuación, se detalla la complejidad de las estructuras y algoritmos implementados.

### A. Estructuras Secuenciales Dinámicas (Arrays)
Se ha implementado una lógica de crecimiento dinámico (`expandCapacity`) que multiplica por dos el tamaño del array cuando se llena.
* **Crecimiento:** Copiar los elementos al nuevo array cuesta **O(n)**, pero al duplicar el tamaño, las inserciones posteriores son **O(1)**. Esto nos da un coste de inserción **O(1) amortizado**.
* **Pila (`StackImpl`):** Operaciones `push` y `pop` tienen coste **O(1)** amortizado, ya que siempre operamos en el extremo (cima) del array.
* **Cola (`QueueImpl`):** Se ha implementado como un *array circular*. Gracias a esto, tanto `enqueue` (insertar por detrás) como `dequeue` (extraer por el frente) mantienen un coste **O(1)** amortizado.
* **Lista (`ArrayListImpl`):** Acceder a un elemento (`get`) es instantáneo **O(1)**. Sin embargo, insertar o eliminar (`insert`, `delete`) requiere desplazar el resto de elementos del array, resultando en un coste **O(n)**.

### B. Cola de Prioridad (`PriorityQueueImpl`)
Implementada mediante un array secuencial.
* **Insertar (`enqueue`):** Coste **O(1)** amortizado, ya que el elemento se añade directamente al final del array.
* **Extraer (`dequeue`):** Coste **O(n)**, dado que requiere recorrer todo el array para encontrar el elemento con mayor prioridad y, tras extraerlo, desplazar los elementos restantes para cerrar el hueco.

### C. Algoritmo de Paréntesis Equilibrados
* **Complejidad Temporal:** **O(n)**, donde *n* es la longitud de la cadena de texto. Se recorre la cadena exactamente una vez, y las operaciones de la pila interna son de coste constante O(1).
* **Complejidad Espacial:** **O(n)** en el peor de los casos (por ejemplo, una cadena formada exclusivamente por caracteres de apertura `((((((`, los cuales se apilarían todos en memoria).

### D. Diccionario (Tabla Hash) y Cuenta Palabras
* [cite_start]**Tabla Hash (`HashTable`):** Utiliza direccionamiento abierto con cubetas enlazadas. Al mantener siempre un factor de carga igual o inferior a 0.75[cite: 77], las operaciones `put`, `get`, `remove` y `contains` tienen un coste promedio de **O(1)**.
* [cite_start]**Analizador de texto (`CuentaPalabras`):** El coste temporal es lineal, **O(n)**, respecto al número de palabras del fichero[cite: 82]. Al leer línea por línea y procesar cada palabra con operaciones Hash de coste O(1), el tiempo total de ejecución crece de forma directamente proporcional al tamaño del documento.
