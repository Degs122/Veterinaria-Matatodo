package VeterinariaMataTodo;

public class mascota {

    private String nombre;
    private String raza;
    private int edad;
    private float peso;
    private historial_clinico historial;

    public mascota(String nombre, String raza, int edad, float peso) {

        setNombre(nombre);
        setRaza(raza);
        setEdad(edad);
        setPeso(peso);

        this.historial = null; // se asigna después
    }

    // ============================
    //      SETTERS CON VALIDACIÓN
    // ============================

    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public void setRaza(String raza) {
        if (raza == null || raza.trim().isEmpty()) {
            throw new IllegalArgumentException("La raza no puede estar vacía.");
        }
        this.raza = raza.trim();
    }

    public void setEdad(int edad) {
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        this.edad = edad;
    }

    public void setPeso(float peso) {
        if (peso <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que 0.");
        }
        this.peso = peso;
    }

    // ============================
    //      MÉTODOS ESPECIALES
    // ============================

    public void asignarHistorial(historial_clinico historial) {
        if (historial == null) {
            throw new IllegalArgumentException("El historial no puede ser nulo.");
        }
        this.historial = historial;
    }

    public int obtenerEdadHumana() {
        return edad * 7;
    }

    // ============================
    //      GETTERS
    // ============================

    public String getNombre() {
        return nombre;
    }

    public String getRaza() {
        return raza;
    }

    public historial_clinico getHistorial() {
        return historial;
    }

    public int getEdad() {
        return edad;
    }

    public float getPeso() {
        return peso;
    }
}
