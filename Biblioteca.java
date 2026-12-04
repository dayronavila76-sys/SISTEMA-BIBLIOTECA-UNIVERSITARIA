package biblioteca;

import java.util.ArrayList;

public class Biblioteca {
    private final ArrayList<Libro> libros = new ArrayList<>();
    private final ArrayList<Usuario> usuarios = new ArrayList<>();
    private final ArrayList<Prestamo> prestamos = new ArrayList<>();
    private int siguientePrestamo = 1;

    // Valida los campos antes de modificar las colecciones.
    private String validar(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty())
            throw new IllegalArgumentException(campo + " no puede estar vacío.");
        return valor.trim();
    }
    public Libro buscarLibro(String codigo) {
        for (Libro libro : libros)
            if (libro.getCodigo().equalsIgnoreCase(codigo)) return libro;
        return null;
    }
    public Usuario buscarUsuario(String codigo) {
        for (Usuario usuario : usuarios)
            if (usuario.getCodigo().equalsIgnoreCase(codigo)) return usuario;
        return null;
    }
    public void registrarLibro(String codigo, String titulo, String autor) {
        codigo = validar(codigo, "Código");
        titulo = validar(titulo, "Título");
        autor = validar(autor, "Autor");
        if (buscarLibro(codigo) != null) throw new IllegalArgumentException("Código de libro duplicado.");
        libros.add(new Libro(codigo, titulo, autor));
    }
    public void registrarUsuario(String codigo, String nombre) {
        codigo = validar(codigo, "Código");
        nombre = validar(nombre, "Nombre");
        if (buscarUsuario(codigo) != null) throw new IllegalArgumentException("Código de usuario duplicado.");
        usuarios.add(new Usuario(codigo, nombre));
    }
    public Prestamo prestarLibro(String codigoLibro, String codigoUsuario) {
        Libro libro = buscarLibro(validar(codigoLibro, "Código de libro"));
        Usuario usuario = buscarUsuario(validar(codigoUsuario, "Código de usuario"));
        if (libro == null) throw new IllegalArgumentException("Libro no registrado.");
        if (usuario == null) throw new IllegalArgumentException("Usuario no registrado.");
        if (!libro.isDisponible()) throw new IllegalStateException("El libro no está disponible.");
        Prestamo prestamo = new Prestamo(siguientePrestamo++, libro, usuario);
        prestamos.add(prestamo);
        libro.setDisponible(false);
        return prestamo;
    }
    public void devolverLibro(int codigoPrestamo) {
        for (Prestamo prestamo : prestamos) {
            if (prestamo.getCodigo() == codigoPrestamo) {
                prestamo.devolver();
                return;
            }
        }
        throw new IllegalArgumentException("Préstamo no encontrado.");
    }
    public ArrayList<Libro> getLibros() {
        return new ArrayList<>(libros);
    }
    public ArrayList<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }
    public ArrayList<Prestamo> getPrestamos() {
        return new ArrayList<>(prestamos);
    }
    public ArrayList<Libro> getLibrosDisponibles() {
        ArrayList<Libro> disponibles = new ArrayList<>();
        for (Libro libro : libros) if (libro.isDisponible()) disponibles.add(libro);
        return disponibles;
    }
}
