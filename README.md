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