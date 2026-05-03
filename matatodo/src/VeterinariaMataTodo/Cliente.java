package VeterinariaMataTodo;

import java.util.ArrayList;
import java.util.Collections;

public class Cliente extends persona {

    private String correo;
    private ArrayList<mascota> mascotas;
    private ArrayList<cita> citas;

    public Cliente(String nombre, String telefono, String direccion, String correo) {
        super(nombre, telefono, direccion);
        setCorreo(correo);

        this.mascotas = new ArrayList<>();
        this.citas = new ArrayList<>();
    }

    // ============================
    //      IMPLEMENTACIÓN ABSTRACTA
    // ============================

    @Override
    public String getTipoPersona() {
        return "Cliente";
    }

    // ============================
    //      SETTER CON VALIDACIÓN
    // ============================

    public void setCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede estar vacío.");
        }
        if (!correo.contains("@") || !correo.contains(".")) {
            throw new IllegalArgumentException("El correo no tiene un formato válido.");
        }
        this.correo = correo.trim();
    }

    public String getCorreo() {
        return correo;
    }

    // ============================
    //      MÉTODOS DE NEGOCIO
    // ============================

    public void registrarMascota(mascota mascota) {
        if (mascota == null) {
            throw new IllegalArgumentException("La mascota no puede ser nula.");
        }
        mascotas.add(mascota);
    }

    public cita solicitarCita(cita cita) {
        if (cita == null) {
            throw new IllegalArgumentException("La cita no puede ser nula.");
        }
        citas.add(cita);
        return cita;
    }

    // ============================
    //      GETTERS PROTEGIDOS
    // ============================

    public ArrayList<mascota> getMascotas() {
        return new ArrayList<>(mascotas);
    }

    public ArrayList<cita> getCitas() {
        return new ArrayList<>(citas);
    }
}
