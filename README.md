# S1.04 - Java Testing

**Descripción**: Ejercicios en Java para practicar los tests unitarios con JUnit 5 y AssertJ.

## Tecnologías
- Java 21
- Maven
- JUnit 5
- AssertJ
- IntelliJ IDEA
- Git y GitHub (Gitflow + Conventional Commits)

## Instalación y ejecución
1. Clonar el repositorio: `git clone https://github.com/Amdrew-m/S1.04-testing.git`
2. Abrir la carpeta en IntelliJ IDEA.
3. Abrir la clase de tests del ejercicio y pulsar el triángulo verde.

---

## Nivel 1 - Ejercicio 1: Biblioteca

### Enunciado
Crear una clase que gestione los libros de una biblioteca, sin títulos duplicados, y comprobar con tests de JUnit que sus métodos funcionan.

### Estructura
```
src/main/java/level1/exercise1/
├── model/
│   └── Book.java                → representa un libro, con su título
└── services/
    └── LibraryService.java      → gestiona la lista de libros
src/test/java/level1/exercise1/
└── services/
    └── LibraryServiceTest.java  → comprueba los métodos de LibraryService
```

### Qué comprueban los tests
- La lista de libros existe.
- Hay tres libros después de añadir tres.
- Cada libro está en su posición.
- Se obtiene el título correcto según la posición.
- Se puede añadir un libro en una posición concreta.
- Al eliminar un libro, queda uno menos.
- La lista ordenada no cambia la original.
- No se pueden repetir títulos.

### Lo que he aprendido / decisiones
- Un test sirve para validar que los métodos cumplen con su función.
- `setUp()` contiene lo que se repetiría en todos los tests. Con `@BeforeEach` se crea una biblioteca nueva antes de cada uno, así ningún test afecta a otro.
- `getSortedBooks()` ordena una copia de la lista. Así la biblioteca conserva el orden en que se añadieron los libros.

---

## Nivel 1 - Ejercicio 2: Letra del DNI

### Enunciado
Crear una clase que calcule la letra de un DNI a partir de su número, y comprobarla con un test parametrizado de al menos 10 casos. Validar también los números que no son correctos.

### Estructura
```
src/main/java/level1/exercise2/
└── CalculoDni.java              → calcula la letra de un DNI
src/test/java/level1/exercise2/
└── CalculoDniTest.java          → comprueba el cálculo de la letra
```

### Qué comprueban los tests
- La letra es correcta en 10 DNI diferentes.
- Los números negativos o de más de 8 cifras lanzan una excepción.

### Lo que he aprendido / decisiones
- La letra se calcula con el resto de dividir el número del DNI entre 23. Ese resto es la posición de la letra en la lista oficial de 23 letras.
- Con un test parametrizado escribo la comprobación una sola vez y se repite con cada línea de datos, ya sean 10, 20 o 30.
- Uso `throw` y no `println` porque `println` solo muestra el mensaje y el programa sigue. `throw` para el método y dice qué ha fallado.

---

## Nivel 1 - Ejercicio 3: Control de excepciones

### Enunciado
Crear una clase con un método que provoque una `ArrayIndexOutOfBoundsException`, y comprobar con un test de JUnit que la excepción se lanza cuando corresponde.

### Estructura
```
src/main/java/level1/exercise3/
└── Playlist.java                → guarda canciones y responde la de una posición
src/test/java/level1/exercise3/
└── PlaylistTest.java            → comprueba que salta la excepción
```

### Qué comprueban los tests
- Al pedir una posición que no existe, salta la excepción.

### Lo que he aprendido / decisiones
- Un array de 3 elementos tiene las posiciones 0, 1 y 2. Tener 3 elementos no es lo mismo que pedir la posición 3, que no existe.
- El test se asegura de que salte el error cuando alguien pide un índice que no existe. Si no salta, el test sale en rojo.
- Aquí no hace falta escribir `throw`, porque Java ya lanza este error solo. En el ejercicio 2 sí, porque Java no conoce las reglas de un DNI.

---

## Nivel 2: AssertJ

### Enunciado
Resolver siete ejercicios cortos con AssertJ, una librería para escribir validaciones más fáciles de leer que las de JUnit.

### Estructura
```
src/test/java/level2/
└── AssertJTest.java             → los siete ejercicios, un test para cada uno
```

Usa las clases `Book` y `Playlist` del nivel 1.

### Qué comprueban los tests
- Dos números son iguales y otro es diferente.
- Dos variables son el mismo objeto y otra no.
- Dos arrays de números son idénticos.
- Una lista con objetos de varios tipos contiene lo que debe, con orden y sin orden, y no contiene un libro que no se añadió.
- Un map contiene una key.
- Al pedir una posición que no existe en el array, salta la excepción.
- Un `Optional` está vacío.

### Lo que he aprendido / decisiones
- AssertJ me resulta más fácil de leer que JUnit, porque es como decirlo en forma hablada: `firstNumber` es igual a `secondNumber`.
- Cada objeto creado con `new` ocupa un espacio nuevo en la memoria. Por eso dos libros con el mismo título son dos objetos diferentes.
- Para que el test de la excepción salga en verde, tiene que saltar el error. Si pido la posición 1, que sí existe, sale en rojo.
- La validación empieza siempre por `assertThat`. Si no, el test puede salir en verde sin validar nada.