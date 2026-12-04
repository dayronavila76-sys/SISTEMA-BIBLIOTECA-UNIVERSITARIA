package biblioteca;

import java.util.Scanner;

public class Main {
    private static final Scanner teclado = new Scanner(System.in);
    private static final Biblioteca biblioteca = new Biblioteca();

    public static void main(String[] args) {
        int opcion = -1;
        do {
            mostrarMenu();
            if (!teclado.hasNextLine()) break;
            try {
                opcion = Integer.parseInt(teclado.nextLine().trim());
                switch (opcion) {
                    case 1:
                        String codigoLibro = leer("Código: ");
                        String titulo = leer("Título: ");
                        String autor = leer("Autor: ");
                        biblioteca.registrarLibro(codigoLibro, titulo, autor);
                        System.out.println("Libro registrado correctamente."); break;
                    case 2:
                        String codigoUsuario = leer("Código: ");
                        String nombre = leer("Nombre: ");
                        biblioteca.registrarUsuario(codigoUsuario, nombre);
                        System.out.println("Usuario registrado correctamente."); break;
                    case 3:
                        String libro = leer("Código del libro: ");
                        String usuario = leer("Código del usuario: ");
                        Prestamo prestamo = biblioteca.prestarLibro(libro, usuario);
                        System.out.println("Préstamo registrado. Número: " + prestamo.getCodigo()); break;
                    case 4:
                        biblioteca.devolverLibro(Integer.parseInt(leer("Número de préstamo: ")));
                        System.out.println("Devolución registrada correctamente."); break;
                    case 5: System.out.println("--- LIBROS REGISTRADOS ---");
                        if (biblioteca.getLibros().isEmpty()) {
                            System.out.println("No hay registros.");
                        } else {
                            for (Libro dato : biblioteca.getLibros()) {
                                System.out.println(dato);
                            }
                        } break;
                    case 6: System.out.println("--- LIBROS DISPONIBLES ---");
                        if (biblioteca.getLibrosDisponibles().isEmpty()) {
                            System.out.println("No hay registros.");
                        } else {
                            for (Libro dato : biblioteca.getLibrosDisponibles()) {
                                System.out.println(dato);
                            }
                        } break;
                    case 7: System.out.println("--- USUARIOS REGISTRADOS ---");
                        if (biblioteca.getUsuarios().isEmpty()) {
                            System.out.println("No hay registros.");
                        } else {
                            for (Usuario dato : biblioteca.getUsuarios()) {
                                System.out.println(dato);
                            }
                        } break;
                    case 8: System.out.println("--- HISTORIAL DE PRÉSTAMOS ---");
                        if (biblioteca.getPrestamos().isEmpty()) {
                            System.out.println("No hay registros.");
                        } else {
                            for (Prestamo dato : biblioteca.getPrestamos()) {
                                System.out.println(dato);
                            }
                        } break;
                    case 0: System.out.println("Gracias por utilizar el sistema."); break;
                    default: System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: ingrese un número entero válido.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (java.util.NoSuchElementException e) {
                break;
            }
        } while (opcion != 0);
        teclado.close();
    }
    private static String leer(String mensaje) {
        System.out.print(mensaje);
        return teclado.nextLine().trim();
    }
    private static void mostrarMenu() {
        String[] opciones = {"Registrar libro", "Registrar usuario", "Realizar préstamo",
            "Registrar devolución", "Mostrar todos los libros", "Mostrar libros disponibles",
            "Mostrar usuarios", "Mostrar historial de préstamos"};
        System.out.println("\n==========================================");
        System.out.println("   SISTEMA DE BIBLIOTECA UNIVERSITARIA");
        System.out.println("==========================================");
        for (int i = 0; i < opciones.length; i++) System.out.println((i + 1) + ". " + opciones[i]);
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }
}
