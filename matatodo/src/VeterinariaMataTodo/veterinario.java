package VeterinariaMataTodo;

public class veterinario extends persona {

    private String especialidad;
    private String idVeterinaria;

    public veterinario(String nombre, String telefono, String direccion,
                       String especialidad, String idVeterinaria) {

        super(nombre, telefono, direccion);

        setEspecialidad(especialidad);
        setIdVeterinaria(idVeterinaria);
    }

    // ============================
    //      IMPLEMENTACIÓN ABSTRACTA
    // ============================

    @Override
    public String getTipoPersona() {
        return "Veterinario";
    }

    // ============================
    //      SETTERS CON VALIDACIÓN
    // ============================

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            throw new IllegalArgumentException("La especialidad no puede estar vacía.");
        }
        this.especialidad = especialidad.trim();
    }

    public void setIdVeterinaria(String idVeterinaria) {
        if (idVeterinaria == null || idVeterinaria.trim().isEmpty()) {
            throw new IllegalArgumentException("El código profesional no puede estar vacío.");
        }
        this.idVeterinaria = idVeterinaria.trim();
    }

    // ============================
    //      MÉTODOS DE NEGOCIO
    // ============================

    public void atenderCita(cita cita) {
        if (cita == null) {
            throw new IllegalArgumentException("La cita no puede ser nula.");
        }
        cita.confirmarCita();
    }

    public String emitirDiagnostico(String solicitud) {
        if (solicitud == null || solicitud.trim().isEmpty()) {
            return "No se proporcionó información para emitir diagnóstico.";
        }
        return "Diagnóstico emitido por el veterinario: " + solicitud.trim();
    }

    // ============================
    //      GETTERS
    // ============================

    public String getEspecialidad() {
        return especialidad;
    }

    public String getCodigoProfesional() {
        return idVeterinaria;
    }
}


