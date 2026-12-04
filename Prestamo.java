package biblioteca;

import java.time.LocalDate;

public class Prestamo {
    private final int codigo;
    private final Libro libro;
    private final Usuario usuario;
    private final LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;

    public Prestamo(int codigo, Libro libro, Usuario usuario) {
        this.codigo = codigo;
        this.libro = libro;
        this.usuario = usuario;
        this.fechaPrestamo = LocalDate.now();
    }
    public int getCodigo() {
        return codigo;
    }
    public Libro getLibro() {
        return libro;
    }
    public Usuario getUsuario() {
        return usuario;
    }
    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }
    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }
    public boolean isActivo() {
        return fechaDevolucion == null;
    }
    void devolver() {
        if (!isActivo()) throw new IllegalStateException("El préstamo ya fue devuelto.");
        fechaDevolucion = LocalDate.now();
        libro.setDisponible(true);
    }
    @Override
    public String toString() {
        String estado;
        if (isActivo()) {
            estado = "Activo";
        } else {
            estado = "Devuelto: " + fechaDevolucion;
        }
        return codigo + " | " + libro.getTitulo() + " (" + libro.getCodigo() + ") | " +
                usuario.getNombre() + " (" + usuario.getCodigo() + ") | " + fechaPrestamo +
                " | " + estado;
    }
}
