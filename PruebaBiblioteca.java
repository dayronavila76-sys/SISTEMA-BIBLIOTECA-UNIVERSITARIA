import biblioteca.*;

public class PruebaBiblioteca {
    private static int total = 0;
    private static void verificar(boolean condicion, String nombre) {
        if (!condicion) throw new AssertionError(nombre);
        total++;
        System.out.println("OK: " + nombre);
    }
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca();
        verificar(b.getLibros().isEmpty(), "Catálogo inicial vacío");
        b.registrarLibro("L001", "Fundamentos de Java", "Autor de ejemplo");
        b.registrarUsuario("U001", "Estudiante de ejemplo");
        verificar(b.getLibrosDisponibles().size() == 1, "Registro de libro");
        verificar(b.getUsuarios().size() == 1, "Registro de usuario");
        try {
            b.registrarLibro("l001", "Otro", "Autor");
            verificar(false, "Libro duplicado");
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(true, "Libro duplicado");
        }
        try {
            b.registrarUsuario("u001", "Otro");
            verificar(false, "Usuario duplicado");
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(true, "Usuario duplicado");
        }
        try {
            b.registrarLibro("", "Otro", "Autor");
            verificar(false, "Campo vacío");
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(true, "Campo vacío");
        }
        try {
            b.prestarLibro("L999", "U001");
            verificar(false, "Libro inexistente");
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(true, "Libro inexistente");
        }
        try {
            b.prestarLibro("L001", "U999");
            verificar(false, "Usuario inexistente");
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(true, "Usuario inexistente");
        }
        Prestamo p = b.prestarLibro("L001", "U001");
        verificar(p.isActivo() && b.getLibrosDisponibles().isEmpty(), "Préstamo y actualización de disponibilidad");
        try {
            b.prestarLibro("L001", "U001");
            verificar(false, "Préstamo duplicado");
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(true, "Préstamo duplicado");
        }
        b.devolverLibro(p.getCodigo());
        verificar(!p.isActivo() && b.getLibrosDisponibles().size() == 1, "Devolución correcta");
        try {
            b.devolverLibro(p.getCodigo());
            verificar(false, "Devolución duplicada");
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(true, "Devolución duplicada");
        }
        try {
            b.devolverLibro(999);
            verificar(false, "Préstamo inexistente");
        } catch (IllegalArgumentException | IllegalStateException e) {
            verificar(true, "Préstamo inexistente");
        }
        b.prestarLibro("L001", "U001");
        verificar(b.getPrestamos().size() == 2 && !p.isActivo(), "Historial y nuevo préstamo");
        System.out.println("Pruebas superadas: " + total);
    }
}
