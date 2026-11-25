package persistencia;
import modelo.Libro;
import modelo.Usuario;

import java.nio.file.Path;

public class UsuarioRepositorio extends RepositorioCsv<Usuario>{


    public UsuarioRepositorio(Path ruta) {
        super(ruta);
        cargar();
    }

    @Override
    protected Usuario parsear(String[] campos) {
        if(campos.length != 4){
            throw new IllegalArgumentException("Faltan campos para crear el usuario");
        }
        return new Usuario(
                campos[0],
                campos[1],
                campos[2],
                campos[3]
        ) {
            @Override
            public int getMaxPrestamos() {
                return 0;
            }

            @Override
            public int getDiasPrestamo() {
                return 0;
            }
        };
    }
}
