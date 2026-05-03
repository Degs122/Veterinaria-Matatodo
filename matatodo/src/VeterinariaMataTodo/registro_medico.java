package VeterinariaMataTodo;

import java.util.Date;

public class registro_medico implements ifacturable {

    private Date fechaConsulta;
    private String sintomas;      // funciona como "tipo"
    private String diagnostico;
    private String tratamiento;
    private float costo;

    public registro_medico(Date fechaConsulta, String sintomas, String diagnostico,
                           String tratamiento, float costo) {

        setFechaConsulta(fechaConsulta);
        setSintomas(sintomas);
        setDiagnostico(diagnostico);
        setTratamiento(tratamiento);
        setCosto(costo);
    }

    // ============================
    //      SETTERS CON VALIDACIÓN
    // ============================

    public void setFechaConsulta(Date fechaConsulta) {
        if (fechaConsulta == null) {
            throw new IllegalArgumentException("La fecha de consulta no puede ser nula.");
        }
        this.fechaConsulta = fechaConsulta;
    }

    public void setSintomas(String sintomas) {
        if (sintomas == null || sintomas.trim().isEmpty()) {
            throw new IllegalArgumentException("Los síntomas no pueden estar vacíos.");
        }
        this.sintomas = sintomas.trim();
    }

    public void setDiagnostico(String diagnostico) {
        if (diagnostico == null || diagnostico.trim().isEmpty()) {
            throw new IllegalArgumentException("El diagnóstico no puede estar vacío.");
        }
        this.diagnostico = diagnostico.trim();
    }

    public void setTratamiento(String tratamiento) {
        if (tratamiento == null || tratamiento.trim().isEmpty()) {
            throw new IllegalArgumentException("El tratamiento no puede estar vacío.");
        }
        this.tratamiento = tratamiento.trim();
    }

    public void setCosto(float costo) {
        if (costo < 0) {
            throw new IllegalArgumentException("El costo no puede ser negativo.");
        }
        this.costo = costo;
    }

    // ============================
    //      MÉTODOS DE NEGOCIO
    // ============================

    public boolean modificarTratamientos(String nuevoTratamiento) {
        if (nuevoTratamiento == null || nuevoTratamiento.trim().isEmpty()) {
            return false;
        }
        if (nuevoTratamiento.equalsIgnoreCase(this.tratamiento)) {
            return false; // no tiene sentido cambiarlo por el mismo
        }
        this.tratamiento = nuevoTratamiento.trim();
        return true;
    }

    // ============================
    //      GETTERS
    // ============================

    public Date getFecha() {
        return fechaConsulta;
    }

    public String getTipo() {
        return sintomas;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public float getCosto() {
        return costo;
    }

    // ============================
    //      POLIMORFISMO (ifacturable)
    // ============================

    @Override
    public float getValor() {
        return costo;
    }

    @Override
    public String getDetalle() {
        return "Tratamiento: " + tratamiento + " - Costo: " + costo;
    }

    @Override
    public float calcularMonto() {
        return costo;
    }

    @Override
    public String generarDetalleCobro() {
        return "Registro médico: " + diagnostico + " - Costo: " + costo;
    }
}
