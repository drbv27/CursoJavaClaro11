# Ejercicios Propuestos - Clase 11

### Ejercicio 1: Simulador de Fila de Banco

**Objetivo:** Practicar el uso de `Queue` para gestionar una fila de espera.

**Requisitos:**
1.  Crea un programa con un menú (1. Llega cliente, 2. Atender cliente, 0. Salir).
2.  Usa una `Queue<String>` para gestionar los clientes.
3.  **Opción 1:** Pide el nombre de un cliente y añádelo a la cola (`.offer()`). Informa quién llegó y cuál es el estado de la fila.
4.  **Opción 2:** Atiende al cliente que está al frente de la cola (`.poll()`). Informa a quién se atendió. Si la cola está vacía, debe indicarlo.
5.  El programa termina cuando el usuario elige la opción 0.

### Ejercicio 2: Traductor Simple (Diccionario)

**Objetivo:** Utilizar un `HashMap` para crear un pequeño diccionario Inglés-Español.

**Requisitos:**
1.  Crea un `HashMap<String, String>` y llénalo con al menos 5 pares de palabras (ej: `mapa.put("house", "casa");`).
2.  Pide al usuario que ingrese una palabra en inglés.
3.  Busca la palabra en el mapa. Si la clave existe, muestra su traducción.
4.  Si la clave no existe (`.get()` devuelve `null`), muestra un mensaje indicando que la palabra no se encontró.

### Ejercicio 3 (Reto): Contador de Frecuencia de Palabras

**Objetivo:** Crear un programa que cuente cuántas veces aparece cada palabra en una frase.

**Requisitos:**
1.  Pide al usuario que ingrese una frase (ej: "hola mundo hola a todos").
2.  Convierte la frase a minúsculas y usa `.split(" ")` para obtener un array de palabras.
3.  Crea un `HashMap<String, Integer>` para almacenar la frecuencia de cada palabra.
4.  Recorre el array de palabras. Por cada palabra:
    * Comprueba si la palabra ya existe como clave en el mapa.
    * Si existe, obtén su valor actual (el contador), súmale 1 y actualiza la entrada con `.put()`.
    * Si no existe, añádela al mapa con un valor de 1.
5.  Al final, recorre el mapa e imprime cada palabra y su frecuencia.

| Operación | Versión que Lanza Excepción | Versión que Devuelve Valor Especial | Descripción |
|---|---|---|---|
| **Añadir** | `add(e)` | `offer(e)` | Añade un elemento al **final** de la cola. `offer` es preferible. |
| **Remover** | `remove()` | `poll()` | Remueve y devuelve el elemento del **principio** de la cola. `poll` devuelve `null` si la cola está vacía. |
| **Examinar** | `element()` | `peek()` | Devuelve el elemento del **principio** sin removerlo. `peek` devuelve `null` si la cola está vacía. |