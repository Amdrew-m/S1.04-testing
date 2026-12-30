# S1.04 - Java Testing

**Descripción**: Ejercicios en Java para practicar los tests unitarios con JUnit 5.

## Tecnologías
- Java 21
- Maven
- JUnit 5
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