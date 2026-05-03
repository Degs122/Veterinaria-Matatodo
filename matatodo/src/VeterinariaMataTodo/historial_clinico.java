package VeterinariaMataTodo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

public class historial_clinico {

    private String idHistorial;
    private Date fechaCreacion;
    private ArrayList<registro_medico> registros;

    public historial_clinico(String idHistorial, Date fechaCreacion) {

        setIdHistorial(idHistorial);
        setFechaCreacion(fechaCreacion);

        this.registros = new ArrayList<>();
    }

    // ============================
    //      SETTERS CON VALIDACIÓN
    // ============================

    public void setIdHistorial(String idHistorial) {
        if (idHistorial == null || idHistorial.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del historial no puede estar vacío.");
        }
        this.idHistorial = idHistorial.trim();
    }

    public void setFechaCreacion(Date fechaCreacion) {
        if (fechaCreacion == null) {
            throw new IllegalArgumentException("La fecha de creación no puede ser nula.");
        }
        this.fechaCreacion = fechaCreacion;
    }

    // ============================
    //      MÉTODOS DE NEGOCIO
    // ============================

    public void agregarRegistro(registro_medico registro) {
        if (registro == null) {
            throw new IllegalArgumentException("El registro médico no puede ser nulo.");
        }
        registros.add(registro);
    }

    public String obtenerResumen() {
        return "Historial " + idHistorial + " con " + registros.size() + " registros.";
    }

    // ============================
    //      GETTERS PROTEGIDOS
    // ============================

    public ArrayList<registro_medico> getRegistros() {
        return new ArrayList<>(registros); // 🔥 devuelve copia
    }

    public String getIdHistorial() {
        return idHistorial;
    }

    public Date getFechaCreacion() {
        return fechaCreacion;
    }
}
