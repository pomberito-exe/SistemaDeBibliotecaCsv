package persistencia;

import excepciones.ElementoNoEncontradoException;
import excepciones.PersistenciaException;
import modelo.Identificable;

import java.util.List;

/**
 * Un contrato para operaciones de almacenamiento para entidades identificables.
 * @param <T> entidad que administra el repositorio
 */
public interface Repositorio<T extends Identificable> {

    /**
     * Devuelve los elementos almacenados en el repositorio.
     * @return los elementos almacenados. Si no hay elementos almacenados retorna la lista vacia
     */
    public List<T> listar();

    /**
     * Devuelve la entidad buscada mediante su identificador.
     * @param id identificador buscado
     * @return entidad buscada
     * @throws ElementoNoEncontradoException si no se encuentra el elemento con el id buscado
    */
    public T buscarPorId(int id) throws ElementoNoEncontradoException;

    /**
     * Almacena un elemento en el repositorio. No requiere validacion en el tamaño de la lista.
     * @param elemento elemento a almacenar.
     * @throws IllegalArgumentException cuando el elemento es {@code null}
     */
    public void guardar(T elemento) throws IllegalArgumentException;

    /**
     * Elimina un elemento almancenado en el respositorio, coincidente con el id buscado.
     * @param id identificador buscado. Si no lo encuentra lanza un {@code NullPointerException}
     * @throws ElementoNoEncontradoException si no se encuentra el elemento con el id buscado
     */
    public void eliminar(int id) throws ElementoNoEncontradoException;

    /**
     * Lee desde un archivo y carga las entidades en las lista.
     * @throws PersistenciaException si no encuentra el archivo
     * @throws PersistenciaException si no puede leer el archivo
     */
    public void cargar() throws PersistenciaException;
}
