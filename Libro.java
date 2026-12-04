package biblioteca;

public class Libro {
    private final String codigo;
    private final String titulo;
    private final String autor;
    private boolean disponible;

    public Libro(String codigo, String titulo, String autor) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }
    public String getCodigo() {
        return codigo;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public boolean isDisponible() {
        return disponible;
    }
    void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    @Override
    public String toString() {
        String estado;
        if (disponible) {
            estado = "Disponible";
        } else {
            estado = "Prestado";
        }
        return codigo + " | " + titulo + " | " + autor + " | " + estado;
    }
}
