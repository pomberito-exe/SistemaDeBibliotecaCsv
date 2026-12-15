package servicio;

import excepciones.ElementoNoEncontradoException;
import excepciones.PrestamoInvalidoException;
import modelo.Libro;
import modelo.Prestamo;
import modelo.Usuario;
import persistencia.LibroRepositorio;
import persistencia.PrestamoRepositorio;
import persistencia.RepositorioCsv;
import persistencia.UsuarioRepositorio;

import java.nio.file.Path;
import java.util.ArrayList;

public class Biblioteca {

    private final Path rutaLibro = Path.of("C:/Juan/personal//SistemaBibliotecaCsv/Datos/libros.csv");
    private final Path rutaUsuario = Path.of("C:/Juan/personal//SistemaBibliotecaCsv/Datos/usuarios.csv");
    private final Path rutaPrestamo = Path.of("C:/Juan/personal//SistemaBibliotecaCsv/Datos/prestamos.csv");

    private static final int CAPACIDAD_MAXIMA_LIBROS = 100;
    private static final int CAPACIDAD_MAXIMA_USUARIOS = 100;
    private static final int CAPACIDAD_MAXIMA_PRESTAMOS = 100;

    LibroRepositorio repositorioLibro;
    RepositorioCsv repositorioUsuario;
    RepositorioCsv repositorioPrestamo;


    public Biblioteca() {
        repositorioLibro = new LibroRepositorio(rutaLibro);
        repositorioUsuario = new UsuarioRepositorio(rutaUsuario);
        repositorioPrestamo = new PrestamoRepositorio(rutaPrestamo);
    }

    public static int getCapacidadMaximaLibros(){
        return CAPACIDAD_MAXIMA_LIBROS;
    }

    public static int getCapacidadMaximaUsuarios(){
        return CAPACIDAD_MAXIMA_USUARIOS;
    }

    public static int getCapacidadMaximaPrestamos(){
        return CAPACIDAD_MAXIMA_PRESTAMOS;
    }

    public void mostrarListado(String repoAMostrar){
        switch (repoAMostrar){
            case "LIBROS":
                repositorioLibro.mostrarLista();
                break;
            case "USUARIOS":
                repositorioUsuario.mostrarLista();
                break;
            case "PRESTAMOS":
                repositorioPrestamo.mostrarLista();
                break;
            default:
                throw new IllegalArgumentException("No se encuentra el listado solicitado: " + repoAMostrar);
        }

    }

    public void cargarElemento(Object elemento){
        if(elemento == null){
            throw new IllegalArgumentException("El elemento a guardar no puede estar vacío");
        }
        if(elemento instanceof Libro){
            repositorioLibro.guardar((Libro)elemento);
        } else if (elemento instanceof Usuario) {
            repositorioUsuario.guardar((Usuario)elemento);
        } else if (elemento instanceof Prestamo){
            if (validarPrestamo((Prestamo) elemento)) {
                repositorioPrestamo.guardar((Prestamo) elemento);
            }
        } else {
            throw new IllegalArgumentException("Elemento inválido: " + elemento.getClass());
        }


    }

    /**
     * Valida que el prestamo tenga relacion con entidades existentes.
     *
     * Evita que el {@link Prestamo} se cree con entidades que no esten registradas en la {@link Biblioteca}
     * @param prestamo prestamo a validar
     * @return {@code true} si el {@link Prestamo#getLibroId() id del libro} existe en {@link Biblioteca#repositorioLibro}
     *         y el libro esta disponible. Si alguna validacion falla, lanza una excepcion
     *         en lugar de devolver {@code false}.
     * @throws ElementoNoEncontradoException si el libro no esta registrado
     * @throws PrestamoInvalidoException si el libro no esta disponible
     */
    private boolean validarPrestamo(Prestamo prestamo) throws ElementoNoEncontradoException {
        //Validacion libro: id existente,
           if(!buscarElemento(prestamo.getLibroId()).isDisponible()){
               throw new PrestamoInvalidoException("El libro con id: " + prestamo.getLibroId() + " no esta disponible");
           }
           return true;
    }

    private Libro buscarElemento(String id) throws ElementoNoEncontradoException {
        Libro libro = repositorioLibro.buscarPorId(Integer.parseInt(id));
        if(libro == null){
            throw new ElementoNoEncontradoException("No existe un libro con id: " + id);
        }
        return libro;
    }

    public void mostrarLibrosDisponibles(){

        for(Libro libro : repositorioLibro.obtenerLibrosDisponibles()){
            System.out.println(libro);
        }
    }

}
