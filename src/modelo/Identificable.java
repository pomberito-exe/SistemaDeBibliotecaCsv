package modelo;

/**
 * Un contrato para las entidades que se identifican mediante un identificar de tipo {@code String}.
 */
public interface Identificable {

    /**
     * Retorna el identificador de la entidad.
     * @return identificar de la entidad
     */
    public String getId();
}
