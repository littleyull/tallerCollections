package libros;

public class Libro {
    private String titulo;
    private String autor;
    private int anio;
    private String isbn;

    public Libro(String titulo, String autor, int anio, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.isbn = isbn;
    }

    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnio() { return anio; }
    public String getIsbn() { return isbn; }

    @Override
    public String toString() {
        return titulo + " (" + anio + ") - " + autor + " [ISBN: " + isbn + "]";
    }
}
