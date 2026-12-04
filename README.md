# Sistema de Gestión de Biblioteca Universitaria

Proyecto final de Taller de Programación — Universidad Tecnológica del Perú, 2026.

## Objetivo
Automatizar el registro de libros, usuarios, préstamos y devoluciones mediante Java y Programación Orientada a Objetos.

## Autores
- Pairazaman Costilla, Gabriel Omar Diego
- Avila Rivera Dayron Angel
- Huaqui Vargas Freddy Smith

Asesor: Omar David Machuca Ñuflo.

## Funcionalidades
1. Registrar libros (código, título, autor).
2. Registrar usuarios (código y nombre).
3. Realizar préstamos.
4. Registrar devoluciones por número de préstamo.
5. Consultar libros registrados.
6. Consultar libros disponibles.
7. Consultar usuarios.
8. Consultar historial de préstamos.

## Requisitos y ejecución
JDK 17 o 21. No requiere bibliotecas externas ni base de datos.

### NetBeans
Descomprimir el ZIP. En NetBeans elegir File > Open Project y seleccionar la carpeta que contiene `pom.xml`. Ejecutar `Main.java` con Run File, o ejecutar el proyecto y seleccionar `biblioteca.Main` si se solicita la clase principal.

### Terminal (desde la raíz del proyecto)
```sh
javac -encoding UTF-8 -d out src/main/java/biblioteca/*.java
java -cp out biblioteca.Main
```
Con Maven instalado también se puede ejecutar `mvn package` y `java -jar target/sistema-biblioteca-universitaria-1.0.0.jar`.

## Ejemplo de uso
Registrar un libro L001, título Fundamentos de Java, autor de ejemplo; registrar un usuario U001, nombre Estudiante de ejemplo. Elegir opción 3 e ingresar ambos códigos. Consultar opción 6: el libro ya no aparecerá disponible. Elegir opción 4 e ingresar el número de préstamo mostrado. El libro volverá a estar disponible. Consultar opción 8 para revisar el historial.

## Conceptos aplicados
- Clases y objetos: Libro, Usuario, Prestamo, Biblioteca y Main.
- Encapsulamiento: atributos privados, getters y cambios de estado controlados.
- Constructores: inicialización de objetos.
- ArrayList: almacenamiento dinámico de libros, usuarios y préstamos.
- Arreglos: opciones del menú.
- Métodos: separación de responsabilidades.
- Excepciones: try-catch, validación de números y reglas de negocio.

## Pruebas
Desde la raíz, después de compilar el programa:
```sh
javac -encoding UTF-8 -cp out -d out pruebas/PruebaBiblioteca.java
java -cp out PruebaBiblioteca
```

## Alcance y limitaciones
Aplicación académica de consola. Cada código de libro representa un ejemplar. Los datos se almacenan en memoria mediante ArrayList y se pierden al cerrar el programa. No incluye autenticación, multas ni base de datos, funcionalidades que no se especifican en el informe. Los datos de ejemplo son ficticios.
