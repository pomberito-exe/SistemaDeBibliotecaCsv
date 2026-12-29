package modelo;

public abstract class Usuario implements Identificable{

    public static int conteoId = 4;

    private String nombreCompleto;
    private String id;
    private String email;
    private String tipoUsuario;
    private int cantidadLibrosAlquilados;

    public abstract int getMaxPrestamos();
    public abstract int getDiasPrestamo();

    public Usuario(String id, String tipoUsuario, String nombreCompleto, String email) {
        if(nombreCompleto == null || nombreCompleto.isBlank()){
            throw new IllegalArgumentException("Nombre no puede estar vacio");
        }
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("DNI no puede estar vacio");
        }
        if(email.isBlank()){
            throw new IllegalArgumentException("Email no puede estar vacio");
        }
        this.id = id;
        this.tipoUsuario = tipoUsuario;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
    }

    public Usuario(String id, String nombreCompleto, String email) {
        if(nombreCompleto == null || nombreCompleto.isBlank()){
            throw new IllegalArgumentException("Nombre no puede estar vacio");
        }
        if(id == null || id.isBlank()){
            throw new IllegalArgumentException("DNI no puede estar vacio");
        }
        if(email.isBlank()){
            throw new IllegalArgumentException("Email no puede estar vacio");
        }
        this.id = id;
        this.nombreCompleto = nombreCompleto;
        this.email = email;
    }

     public boolean puedeAlquilar(){
       if(cantidadLibrosAlquilados >= getMaxPrestamos()){
           return false;
       }
       return true;
     }


    public int incrementarCantidadLibrosAlquilados() {
        return cantidadLibrosAlquilados++;
    }

    public static Usuario crear(String tipoUsuario, String nombreCompleto, String email){
        if(tipoUsuario == null){
            throw new IllegalArgumentException("Se debe indicar el tipo de usuario");
        }
        String id = String.valueOf(conteoId);
        switch (tipoUsuario.toUpperCase().trim()){
            case "ESTUDIANTE":
                conteoId++;
                return new Estudiante(id, tipoUsuario, nombreCompleto, email);
            case "DOCENTE":
                conteoId++;
                return new Docente(id, tipoUsuario, nombreCompleto, email);
            default:
                throw new IllegalArgumentException("Tipo de usuario inválido " + tipoUsuario);
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nombreCompleto='" + nombreCompleto + '\'' +
                ", id='" + id + '\'' +
                ", email='" + email + '\'' +
                ", tipoUsuario='" + tipoUsuario + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object object){
        if(this == object) return true;
        if(!(object instanceof Usuario)){
            return false;
        }
        Usuario otro = (Usuario) object;
        return otro.getId().equals(this.getId());
    }

}
