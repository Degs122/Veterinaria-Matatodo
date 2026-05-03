package VeterinariaMataTodo;

import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Cliente cliente = new Cliente("Juan Pérez", "3001234567", "Calle 10", "juan@mail.com");
        veterinario vet = new veterinario("Dra. Gómez", "3109876543", "Carrera 5", "Dermatología", "VET-001");

        boolean seguirEnPrograma = true;

        while (seguirEnPrograma) {

            System.out.println("\n====================================");
            System.out.println(" BIENVENIDO A LA VETERINARIA MATATODO");
            System.out.println("====================================");
            System.out.println("\n1. Opciones");
            System.out.println("2. Información del veterinario");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            int opcionEntrada = leerEntero(sc);

            switch (opcionEntrada) {

                case 1:
                    menuPrincipal(sc, cliente, vet);
                    break;

                case 2:
                    System.out.println("\n=== Información del Veterinario ===");
                    System.out.println("Nombre: " + vet.getNombre());
                    System.out.println("Teléfono: " + vet.getTelefono());
                    System.out.println("Dirección: " + vet.getDireccion());
                    System.out.println("Especialidad: " + vet.getEspecialidad());
                    System.out.println("Código profesional: " + vet.getCodigoProfesional());
                    break;

                case 3:
                    System.out.println("Gracias por usar la Veterinaria Matatodo.");
                    seguirEnPrograma = false;
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        }

        sc.close();
    }

    // ============================================================
    //                MENÚ PRINCIPAL
    // ============================================================

    private static void menuPrincipal(Scanner sc, Cliente cliente, veterinario vet) {

        boolean mostrarMenu = true;

        while (mostrarMenu) {

            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Registrar Mascota");
            System.out.println("2. Ver Mascotas Registradas");
            System.out.println("3. Solicitar Cita");
            System.out.println("4. Registrar Medicamentos");
            System.out.println("5. Generar Factura");
            System.out.println("6. Ver historial clínico");
            System.out.println("7. Volver al menú de entrada");
            System.out.print("Seleccione una opción: ");

            int opcion = leerEntero(sc);

            switch (opcion) {

                case 1:
                    registrarMascota(sc, cliente);
                    break;

                case 2:
                    verMascotas(cliente);
                    break;

                case 3:
                    solicitarCita(sc, cliente);
                    break;

                case 4:
                    registrarMedicamentos(sc, cliente);
                    break;

                case 5:
                    generarFactura(sc, cliente);
                    break;

                case 6:
                    verHistorialClinico(sc, cliente);
                    break;

                case 7:
                    System.out.println("Regresando al menú de entrada...");
                    mostrarMenu = false;
                    continue;

                default:
                    System.out.println("Opción inválida.");
                    continue;
            }

            if (!preguntarMenu(sc)) {
                mostrarMenu = false;
            }
        }
    }

    // ============================================================
    //               MÉTODOS DEL PROGRAMA
    // ============================================================

    private static void registrarMascota(Scanner sc, Cliente cliente) {
        System.out.println("\n=== Registrar Mascota ===");

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Raza: ");
        String raza = sc.nextLine();

        int edadAnios = leerEnteroEnRango(sc, "Edad en AÑOS : ", 0, 30);
        int edadMeses = leerEnteroEnRango(sc, "Edad en MESES (0-11): ", 0, 11);
        float edadTotal = edadAnios + (edadMeses / 12f);
        float peso = leerFloatPositivo(sc, "Peso en KILOGRAMOS (decimales permitidos): ");

        mascota mascota = new mascota(nombre, raza, (int) edadTotal, peso);

        // 🔥 Historial único por mascota
        historial_clinico historial = new historial_clinico(
                "HIST-" + nombre + "-" + System.currentTimeMillis(),
                new Date()
        );

        mascota.asignarHistorial(historial);
        cliente.registrarMascota(mascota);

        System.out.println("\nMascota registrada exitosamente.");
    }

    private static void verMascotas(Cliente cliente) {
        System.out.println("\n=== Mascotas Registradas ===");

        ArrayList<mascota> mascotas = cliente.getMascotas();

        if (mascotas.isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }

        for (mascota m : mascotas) {
            System.out.println("-----------------------------");
            System.out.println("Nombre: " + m.getNombre());
            System.out.println("Raza: " + m.getRaza());
            System.out.println("Edad: " + m.getEdad() + " años");
            System.out.println("Peso: " + m.getPeso() + " kg");
        }
        System.out.println("-----------------------------");
    }

    private static void solicitarCita(Scanner sc, Cliente cliente) {
        System.out.println("\n=== Solicitar Cita ===");

        if (cliente.getMascotas().isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }

        System.out.println("Seleccione la mascota para la cita:");
        ArrayList<mascota> mascotas = cliente.getMascotas();

        for (int i = 0; i < mascotas.size(); i++) {
            mascota m = mascotas.get(i);
            System.out.println((i + 1) + ". " + m.getNombre() + " (" + m.getRaza() + ")");
        }

        int index = leerEntero(sc) - 1;

        if (index < 0 || index >= mascotas.size()) {
            System.out.println("Selección inválida.");
            return;
        }

        mascota mascotaSeleccionada = mascotas.get(index);

        System.out.println("\nTipo de cita:");
        System.out.println("1. Consulta ($30.000)");
        System.out.println("2. Urgencia ($50.000)");
        System.out.print("Seleccione una opción: ");

        int tipo = leerEntero(sc);

        String motivo = (tipo == 1) ? "Consulta" : "Urgencia";

        cita cita = new cita(new Date(), motivo, "Pendiente", mascotaSeleccionada);

        cliente.solicitarCita(cita);

        System.out.println("\nCita registrada exitosamente para la mascota:");
        System.out.println("Nombre: " + mascotaSeleccionada.getNombre());
        System.out.println("Tipo de cita: " + motivo);
    }

    private static void registrarMedicamentos(Scanner sc, Cliente cliente) {
        System.out.println("\n=== Registrar Medicamentos ===");

        if (cliente.getMascotas().isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }

        System.out.println("Seleccione la mascota:");
        ArrayList<mascota> mascotas = cliente.getMascotas();

        for (int i = 0; i < mascotas.size(); i++) {
            mascota m = mascotas.get(i);
            System.out.println((i + 1) + ". " + m.getNombre() + " (" + m.getRaza() + ")");
        }

        int index = leerEntero(sc) - 1;

        if (index < 0 || index >= mascotas.size()) {
            System.out.println("Selección inválida.");
            return;
        }

        mascota mascota = mascotas.get(index);

        if (mascota.getHistorial() == null) {
            mascota.asignarHistorial(
                    new historial_clinico(
                            "HIST-" + mascota.getNombre() + "-" + System.currentTimeMillis(),
                            new Date()
                    )
            );
        }

        System.out.println("\n¿La mascota vino por consulta o urgencia?");
        System.out.print("(consulta/urgencia): ");
        String tipo = sc.nextLine().trim().toLowerCase();

        float precioMedicamento = 10000f;
        float precioCirugia = 150000f;

        if (tipo.equals("consulta")) {

            int cantidadMedicamentos = (int) (Math.random() * 4);

            if (cantidadMedicamentos == 0) {
                System.out.println("Ya puede mirar la factura.");
                System.out.println("El veterinario decidió que no necesita medicamentos.");
                return;
            }

            registro_medico regMedicamentos = new registro_medico(
                    new Date(),
                    "Consulta",
                    "Medicamentos recetados",
                    "Tratamiento aplicado",
                    cantidadMedicamentos * precioMedicamento
            );

            mascota.getHistorial().agregarRegistro(regMedicamentos);

            System.out.println("Se recetaron " + cantidadMedicamentos + " medicamentos.");
            System.out.println("Total medicamentos: $" + (cantidadMedicamentos * precioMedicamento));
            return;
        }

        if (tipo.equals("urgencia")) {

            int cantidadMedicamentos = (int) (Math.random() * 4);
            int cirugia = (int) (Math.random() * 2);

            float total = cantidadMedicamentos * precioMedicamento;

            if (cantidadMedicamentos > 0) {
                registro_medico regMedicamentos = new registro_medico(
                        new Date(),
                        "Urgencia",
                        "Medicamentos recetados",
                        "Tratamiento aplicado",
                        cantidadMedicamentos * precioMedicamento
                );
                mascota.getHistorial().agregarRegistro(regMedicamentos);
            }

            if (cirugia == 1) {
                registro_medico regCirugia = new registro_medico(
                        new Date(),
                        "Urgencia",
                        "Cirugía realizada",
                        "Procedimiento quirúrgico",
                        precioCirugia
                );
                mascota.getHistorial().agregarRegistro(regCirugia);
                total += precioCirugia;
            }

            System.out.println("Medicamentos recetados: " + cantidadMedicamentos);
            System.out.println("¿Hubo cirugía?: " + (cirugia == 1 ? "Sí" : "No"));
            System.out.println("Total tratamiento: $" + total);
            return;
        }

        System.out.println("Tipo inválido. Debe escribir 'consulta' o 'urgencia'.");
    }

    private static void generarFactura(Scanner sc, Cliente cliente) {
        System.out.println("\n=== Generar Factura ===");

        if (cliente.getMascotas().isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }

        System.out.println("Seleccione la mascota para generar la factura:");
        ArrayList<mascota> mascotas = cliente.getMascotas();

        for (int i = 0; i < mascotas.size(); i++) {
            mascota m = mascotas.get(i);
            System.out.println((i + 1) + ". " + m.getNombre() + " (" + m.getRaza() + ")");
        }

        int index = leerEnteroEnRango(sc, "Ingrese el número de la mascota: ", 1, mascotas.size()) - 1;
        mascota mascotaSeleccionada = mascotas.get(index);

        facturacion factura = new facturacion("FAC-" + new Date().getTime(), new Date());

        for (cita c : cliente.getCitas()) {
            if (c.getMascota() == mascotaSeleccionada) {
                factura.agregarItem(c);
            }
        }

        for (registro_medico r : mascotaSeleccionada.getHistorial().getRegistros()) {
            factura.agregarItem(r);
        }

        float totalCitas = 0;
        float totalMedicamentos = 0;
        float totalCirugias = 0;

        StringBuilder sb = new StringBuilder();
        sb.append("\n===== FACTURA =====\n\n");
        sb.append("Mascota: ").append(mascotaSeleccionada.getNombre()).append("\n\n");

        for (ifacturable item : factura.getItems()) {

            if (item instanceof cita) {
                totalCitas += item.calcularMonto();
                sb.append("Cita / Consulta: $").append(item.calcularMonto()).append("\n");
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

        sb.append("\n---------------------------\n");
        sb.append("Valor total citas: $").append(totalCitas).append("\n");
        sb.append("Valor total medicamentos: $").append(totalMedicamentos).append("\n");
        sb.append("Valor total cirugías: $").append(totalCirugias).append("\n");
        sb.append("TOTAL A PAGAR: $").append(totalCitas + totalMedicamentos + totalCirugias).append("\n");
        sb.append("---------------------------\n");

        System.out.println(sb.toString());
    }

    private static void verHistorialClinico(Scanner sc, Cliente cliente) {
        System.out.println("\n=== Ver Historial Clínico ===");

        if (cliente.getMascotas().isEmpty()) {
            System.out.println("No hay mascotas registradas.");
            return;
        }

        ArrayList<mascota> mascotas = cliente.getMascotas();
        System.out.println("Seleccione la mascota:");

        for (int i = 0; i < mascotas.size(); i++) {
            mascota m = mascotas.get(i);
            System.out.println((i + 1) + ". " + m.getNombre() + " (" + m.getRaza() + ")");
        }

        int index = leerEnteroEnRango(sc, "Ingrese el número de la mascota: ", 1, mascotas.size()) - 1;
        mascota mascotaSeleccionada = mascotas.get(index);

        if (mascotaSeleccionada.getHistorial() == null ||
                mascotaSeleccionada.getHistorial().getRegistros().isEmpty()) {

            System.out.println("\nLa mascota no tiene historial clínico.");
            return;
        }

        System.out.println("\n========================================");
        System.out.println(" HISTORIAL CLÍNICO DE " + mascotaSeleccionada.getNombre().toUpperCase());
        System.out.println("========================================");

        int contador = 1;

        for (registro_medico r : mascotaSeleccionada.getHistorial().getRegistros()) {

            System.out.println("\n" + contador + ") Fecha: " + r.getFecha());
            System.out.println("   Tipo: " + r.getTipo());
            System.out.println("   Diagnóstico: " + r.getDiagnostico());
            System.out.println("   Tratamiento: " + r.getTratamiento());
            System.out.println("   Costo: $" + r.getCosto());
            System.out.println("----------------------------------------");

            contador++;
        }
    }

    // ============================================================
    //                    UTILIDADES
    // ============================================================

    private static int leerEntero(Scanner sc) {
        while (true) {
            try {
                int num = sc.nextInt();
                sc.nextLine();
                return num;
            } catch (InputMismatchException e) {
                System.out.println("Debe ingresar un número válido.");
                sc.nextLine();
            }
        }
    }

    private static boolean preguntarMenu(Scanner sc) {
        while (true) {
            System.out.print("\n¿Desea ver el menú nuevamente? (si/no): ");
            String r = sc.nextLine().trim().toLowerCase();

            if (r.equals("si")) return true;
            if (r.equals("no")) return false;

            System.out.println("Respuesta inválida.");
        }
    }

    private static int leerEnteroEnRango(Scanner sc, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);

            try {
                int valor = Integer.parseInt(sc.nextLine());

                if (valor < min || valor > max) {
                    System.out.println("Valor fuera del rango permitido (" + min + " - " + max + "). Intente de nuevo.");
                    continue;
                }

                return valor;

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ingresar un número entero.");
            }
        }
    }

    private static float leerFloatPositivo(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);

            try {
                float valor = Float.parseFloat(sc.nextLine());

                if (valor <= 0) {
                    System.out.println("El peso debe ser mayor que 0.");
                    continue;
                }

                return valor;

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Debe ingresar un número decimal.");
            }
        }
    }
}
