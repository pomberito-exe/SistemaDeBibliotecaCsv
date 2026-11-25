package modelo;

public class Estudiante extends Usuario{

    final static int MAX_LIBROS = 3;
    final static int MAX_DIAS = 7;

    public Estudiante(String dni, String tipoUsuario, String nombreCompleto, String email) {
        super(dni, tipoUsuario, nombreCompleto, email);
    }

    @Override
    public int getMaxPrestamos() {
        return MAX_LIBROS;
    }

    @Override
    public int getDiasPrestamo() {
        return MAX_DIAS;
    }
}
