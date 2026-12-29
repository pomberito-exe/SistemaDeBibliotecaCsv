package modelo;

public class Libro implements Identificable{

    public static int contadorId = 7;

    private int id;
    private String titulo;
    private String autor;
    private int anio;
    private boolean disponible;

    public Libro(String titulo, String autor, int anio, boolean disponible) {
        this.id = contadorId++;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = disponible;
    }

    public Libro(String titulo, String autor, int anio) {
        this.id = contadorId++;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.disponible = true;
    }

    public Libro(int i, String campo, String campo1, int i1, boolean b) {
        this.id = i;
        this.titulo = campo;
        this.autor = campo1;
        this.anio = i1;
        this.disponible = b;
    }


    public String getId() {
        return String.valueOf(id);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnio() {
        return anio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public String toString() {
        return "Libro{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anio=" + anio +
                ", disponible=" + disponible +
                '}';
    }

    @Override
    public boolean equals(Object object){
        if(this == object) return true;
        if(!(object instanceof Libro)){
            return false;
        }
        Libro otro = (Libro) object;
        return otro.getId() == this.getId();
    }
}
