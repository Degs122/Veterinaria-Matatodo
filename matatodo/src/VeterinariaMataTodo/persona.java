package VeterinariaMataTodo;

public abstract class persona {

    private String nombre;
    private String telefono;
    private String direccion;

    public persona(String nombre, String telefono, String direccion) {
        setNombre(nombre);
        setTelefono(telefono);
        setDireccion(direccion);
    }

    // ============================
    //      MÉTODO ABSTRACTO
    // ============================

    public abstract String getTipoPersona();

    // ============================
    //      SETTERS CON VALIDACIÓN
    // ============================

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }
        this.telefono = telefono.trim();
    }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.trim().isEmpty()) {
            throw new IllegalArgumentException("La dirección no puede estar vacía.");
        }
        this.direccion = direccion.trim();
    }

    // ============================
    //      MÉTODO DE NEGOCIO
    // ============================

    public boolean actualizarDatos(String telefono, String direccion) {
        if (telefono == null || telefono.trim().isEmpty()) return false;
        if (direccion == null || direccion.trim().isEmpty()) return false;

        this.telefono = telefono.trim();
        this.direccion = direccion.trim();
        return true;
    }

    // ============================
    //      GETTERS
    // ============================

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDireccion() {
        return direccion;
    }
}
