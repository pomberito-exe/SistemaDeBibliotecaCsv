package modelo;

public class Docente extends Usuario{

    final static int MAX_LIBROS = 5;
    final static int MAX_DIAS = 15;

    public Docente(String dni, String tipoUsuario, String nombreCompleto, String email) {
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

