package VeterinariaMataTodo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;

public class facturacion {

    private String idFactura;
    private Date fechaEmision;
    private float subtotal;
    private float impuestos;
    private float totalFinal;
    private ArrayList<ifacturable> itemsCobrados;

    public facturacion(String idFactura, Date fechaEmision) {

        setIdFactura(idFactura);
        setFechaEmision(fechaEmision);

        this.itemsCobrados = new ArrayList<>();
        this.subtotal = 0;
        this.impuestos = 0;
        this.totalFinal = 0;
    }

    // ============================
    //      SETTERS CON VALIDACIÓN
    // ============================

    public void setIdFactura(String idFactura) {
        if (idFactura == null || idFactura.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la factura no puede estar vacío.");
        }
        this.idFactura = idFactura.trim();
    }

    public void setFechaEmision(Date fechaEmision) {
        if (fechaEmision == null) {
            throw new IllegalArgumentException("La fecha de emisión no puede ser nula.");
        }
        this.fechaEmision = fechaEmision;
    }

    // ============================
    //      MÉTODOS DE NEGOCIO
    // ============================

    public void agregarItem(ifacturable item) {
        if (item == null) {
            throw new IllegalArgumentException("El item facturable no puede ser nulo.");
        }
        itemsCobrados.add(item);
        calcularTotal(); // 🔥 recalcula automáticamente
    }

    public void calcularTotal() {
        subtotal = 0;

        for (ifacturable item : itemsCobrados) {
            subtotal += item.calcularMonto();
        }

        impuestos = subtotal * 0.19f;
        totalFinal = subtotal + impuestos;
    }

    public String generarImpresion() {
        StringBuilder sb = new StringBuilder();

        sb.append("\n===== FACTURA =====\n");

        float totalCitas = 0;
        float totalMedicamentos = 0;
        float totalCirugias = 0;

        for (ifacturable item : itemsCobrados) {

            if (item instanceof cita) {
                float monto = item.calcularMonto();
                sb.append("Cita / Consulta: $").append(monto).append("\n");
                totalCitas += monto;
            }

            if (item instanceof registro_medico) {
                registro_medico r = (registro_medico) item;

                if (r.getDiagnostico().toLowerCase().contains("cirugía")) {
                    totalCirugias += r.calcularMonto();
                    sb.append("Cirugía: $").append(r.calcularMonto()).append("\n");
                } else {
                    totalMedicamentos += r.calcularMonto();
                    sb.append("Medicamentos / Tratamiento: $").append(r.calcularMonto()).append("\n");
                }
            }
        }

        float total = totalCitas + totalMedicamentos + totalCirugias;

        sb.append("\n---------------------------\n");
        sb.append("Valor total citas: $").append(totalCitas).append("\n");
        sb.append("Valor total medicamentos: $").append(totalMedicamentos).append("\n");
        sb.append("Valor total cirugías: $").append(totalCirugias).append("\n");
        sb.append("TOTAL A PAGAR: $").append(total).append("\n");
        sb.append("---------------------------\n");

        return sb.toString();
    }

    // ============================
    //      GETTERS PROTEGIDOS
    // ============================

    public ArrayList<ifacturable> getItems() {
        return new ArrayList<>(itemsCobrados); // 🔥 devuelve copia
    }

    public String getIdFactura() {
        return idFactura;
    }

    public Date getFechaEmision() {
        return fechaEmision;
    }

    public float getSubtotal() {
        return subtotal;
    }

    public float getImpuestos() {
        return impuestos;
    }

    public float getTotalFinal() {
        return totalFinal;
    }
}
