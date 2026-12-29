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

    /**
     * Guarda una entidad en su repositorio.
     * <p>
     * Si es un {@link Prestamo}, antes de guardarlo lo valida con
     * {@link #validarPrestamo(Prestamo)}. Si el préstamo no es válido, no se guarda.
     *
     * @param elemento el {@link Libro}, {@link Usuario} o {@link Prestamo} a guardar
     * @return el mismo elemento que se guardó
     * @throws IllegalArgumentException si {@code elemento} es {@code null}
     *         o no es un libro, un usuario ni un préstamo
     * @throws ElementoNoEncontradoException si el préstamo tiene un libro o un usuario que no existe
     * @throws PrestamoInvalidoException si el libro no está disponible
     *         o el usuario llegó a su límite de préstamos
     */
    public Object guardarElemento(Object elemento) throws PrestamoInvalidoException{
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
        return elemento;
    }

    /**
     * Revisa que un préstamo se pueda hacer y, si se puede, lo aplica:
     * marca el libro como no disponible y le suma un préstamo al usuario.
     * <p>
     * Revisa, en este orden, que:
     * <ol>
     *     <li>el libro exista;</li>
     *     <li>el libro esté disponible;</li>
     *     <li>el usuario exista;</li>
     *     <li>el usuario no haya llegado a su límite de préstamos.</li>
     * </ol>
     * Los cambios se hacen recién cuando pasaron todas las validaciones:
     * si alguna falla, no se modifica nada.
     *
     * @param prestamo el préstamo a validar
     * @return siempre {@code true}; si algo falla, lanza una excepción en lugar de devolver {@code false}
     * @throws ElementoNoEncontradoException si no existe el libro o el usuario del préstamo
     * @throws PrestamoInvalidoException si el libro no está disponible
     *         o el usuario llegó a su límite de préstamos
     */
    private boolean validarPrestamo(Prestamo prestamo) throws ElementoNoEncontradoException {
        Libro libro = repositorioLibro.buscarPorId(Integer.parseInt(prestamo.getLibroId()));
        if(libro == null){
            throw new ElementoNoEncontradoException("No existe un libro con id: " + prestamo.getLibroId());
        }
        if(!estaDisponible(libro)){
            throw new PrestamoInvalidoException("El libro con id " + prestamo.getLibroId() + " no esta disponible");
        }
        Usuario usuario = (Usuario) repositorioUsuario.buscarPorId(Integer.parseInt(prestamo.getUsuarioId()));
        if(usuario == null){
            throw new ElementoNoEncontradoException("No existe un usuario con id: " + prestamo.getUsuarioId());
        }
        if(!usuario.puedeAlquilar()){
           throw new PrestamoInvalidoException("El usuario ha llegado al límite de prestamos");
        }
        libro.setDisponible(false);
        usuario.incrementarCantidadLibrosAlquilados();
        return true;
    }

    /**
     * Consulta si un libro esta disponible para alquilar. No requiere que el libro exista en {@link #repositorioLibro}
     * @param libro libro consultado
     * @return {@code true} si el libro esta disponible; {@code false} si el libro ya esta prestado
     * @throws NullPointerException si {@code libro} es {@code null}
     */
    private boolean estaDisponible(Libro libro) {
        return libro.isDisponible();
    }
    
    public void mostrarLibrosDisponibles(){
        for(Libro libro : repositorioLibro.obtenerLibrosDisponibles()){
            System.out.println(libro);
        }
    }
}
