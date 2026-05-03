package VeterinariaMataTodo;

import java.util.Date;

public class cita implements ifacturable {

    private Date fechaYHora;
    private String motivo;
    private String estado;
    private mascota mascota;

    public cita(Date fecha, String motivo, String estado, mascota mascota) {

        setFechaYHora(fecha);
        setMotivo(motivo);
        setEstado(estado);
        setMascota(mascota);
    }

    // ============================
    //      SETTERS CON VALIDACIÓN
    // ============================

    public void setFechaYHora(Date fecha) {
        if (fecha == null) {
            throw new IllegalArgumentException("La fecha no puede ser nula.");
        }
        this.fechaYHora = fecha;
    }

    public void setMotivo(String motivo) {
        if (motivo == null || motivo.trim().isEmpty()) {
            throw new IllegalArgumentException("El motivo no puede estar vacío.");
        }
        if (!motivo.equalsIgnoreCase("Consulta") &&
                !motivo.equalsIgnoreCase("Urgencia")) {
            throw new IllegalArgumentException("Motivo inválido. Debe ser Consulta o Urgencia.");
        }
        this.motivo = motivo.trim();
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("El estado no puede estar vacío.");
        }
        if (!estado.equalsIgnoreCase("Pendiente") &&
                !estado.equalsIgnoreCase("Confirmada") &&
                !estado.equalsIgnoreCase("Cancelada")) {
            throw new IllegalArgumentException("Estado inválido.");
        }
        this.estado = estado.trim();
    }

    public void setMascota(mascota mascota) {
        if (mascota == null) {
            throw new IllegalArgumentException("La mascota no puede ser nula.");
        }
        this.mascota = mascota;
    }

    // ============================
    //      MÉTODOS DE NEGOCIO
    // ============================

    public boolean cancelarCita() {
        if (!estado.equalsIgnoreCase("Cancelada")) {
            estado = "Cancelada";
            return true;
        }
        return false;
    }

    public boolean confirmarCita() {
        if (!estado.equalsIgnoreCase("Confirmada")) {
            estado = "Confirmada";
            return true;
        }
        return false;
    }

    // ============================
    //      POLIMORFISMO (ifacturable)
    // ============================

    @Override
    public float calcularMonto() {
        if (motivo.equalsIgnoreCase("Consulta")) return 30000f;
        if (motivo.equalsIgnoreCase("Urgencia")) return 50000f;
        return 0;
    }

    @Override
    public String generarDetalleCobro() {
        return "Cita por motivo: " + motivo + " - Estado: " + estado;
    }

    @Override
    public float getValor() {
        return calcularMonto();
    }

    @Override
    public String getDetalle() {
        return generarDetalleCobro();
    }

    // ============================
    //      GETTERS
    // ============================

    public mascota getMascota() {
        return mascota;
    }

    public Date getFechaYHora() {
        return fechaYHora;
    }

    public String getMotivo() {
        return motivo;
    }

    public String getEstado() {
        return estado;
    }
}

