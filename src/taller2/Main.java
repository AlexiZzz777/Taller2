package taller2;

import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    private static final int MAX = 200;
    //listas manuelaes
    private static Consumo[] consumos = new Consumo[MAX];
    private static int cantConsumos = 0;
    private static Participante[] participantes = new Participante[MAX];
    private static int cantParticipantes = 0;

    public static void main(String[] args) {
        //funciones para menu y lectura de archivos
        cargarArchivos();
        Scanner sc = new Scanner(System.in);
        menuPrincipal(sc);
    }

    private static int leerOpcion(Scanner sc, int minimo, int maximo) {
        while (true) {
            System.out.print("Opcion: ");
            String texto = sc.nextLine().trim();
            try {
                int numero = Integer.parseInt(texto);
                if (numero >= minimo && numero <= maximo) return numero;
            } catch (NumberFormatException e) {
            }
            System.out.println("Error: ingrese un numero entre " + minimo + " y " + maximo + ".");
        }
    }

    private static double leerPositivo(Scanner sc, String pregunta) {
        while (true) {
            System.out.print(pregunta);
            String texto = sc.nextLine().trim();
            try {
                double valor = Double.parseDouble(texto);
                if (valor > 0 && !Double.isNaN(valor) && !Double.isInfinite(valor)) return valor;
            } catch (NumberFormatException e) {
            }
            System.out.println("Error: ingrese un numero mayor que cero.");
        }
    }

    private static String leerFecha(Scanner sc) {
        while (true) {
            System.out.print("Fecha (AAAA-MM-DD): ");
            String fecha = sc.nextLine().trim();
            if (Consumo.fechaValida(fecha)) return fecha;
            System.out.println("Error: fecha invalida.");
        }
    }

    private static String elegirParticipante(Scanner sc) {
        if (cantParticipantes == 0) {
            System.out.println("No existen participantes registrados.");
            return null;
        }
        System.out.println("Consumidores disponibles:");
        for (int i = 0; i < cantParticipantes; i++) {
            System.out.println((i + 1) + ". " + participantes[i].getNombre());
        }
        System.out.println("0. Cancelar");
        int opcion = leerOpcion(sc, 0, cantParticipantes);
        return opcion == 0 ? null : participantes[opcion - 1].getNombre();
    }

    private static boolean existeParticipante(String nombre) {
        for (int i = 0; i < cantParticipantes; i++) {
            if (participantes[i].getNombre().equalsIgnoreCase(nombre)) return true;
        }
        return false;
    }

    private static void menuPrincipal(Scanner sc) { //menu principal
        int op;
        do {
            System.out.println("\nMenu La Fonda del Papu");
            System.out.println("Consumos: " + cantConsumos + " | Participantes: " + cantParticipantes);
            System.out.println("1. Ver registros");
            System.out.println("2. Actualizar registros");
            System.out.println("3. Calcular metricas");
            System.out.println("4. Salir");
            op = leerOpcion(sc, 1, 4);
            if (op == 1) verRegistros(sc);
            else if (op == 2) actualizarRegistros(sc);
            else if (op == 3) calcularMetricas(sc);
        } while (op != 4);
        System.out.println("Hasta luego...");
    }

    private static void verRegistros(Scanner sc) { //registros
        int op;
        do {
            System.out.println("\nVer Registros");
            System.out.println("1. Choripanes");
            System.out.println("2. Terremotos");
            System.out.println("3. Volver");
            op = leerOpcion(sc, 1, 3);
            if (op == 1) mostrarConsumos("Choripan");
            else if (op == 2) mostrarConsumos("Terremoto");
        } while (op != 3);
    }

    private static void mostrarConsumos(String tipo) {
        int cantidad = 0;
        double litrosTotales = 0;
        System.out.println("\n" + tipo + "es:");
        for (int i = 0; i < cantConsumos; i++) {
            Consumo c = consumos[i];
            if (c.getTipo().equals(tipo)) {
                cantidad++;
                System.out.print("#" + (i + 1) + " | " + c.getConsumidor() + " | ");
                if (tipo.equals("Choripan")) {
                    System.out.print(c.getLargo() + " cm x " + c.getAncho() + " cm | ");
                } else {
                    System.out.print(c.getLitros() + " L | ");
                    litrosTotales += c.getLitros();
                }
                System.out.printf("%s | %.2f kcal%n", c.getFecha(), c.calcularKCal());
            }
        }
        System.out.println("Total de registros: " + cantidad);
        if (tipo.equals("Terremoto")) System.out.printf("Litros totales: %.2f L%n", litrosTotales);
    }

    //actualiza registros
    private static void actualizarRegistros(Scanner sc) {
        int op;
        do {
            System.out.println("\nActualizar Registros");
            System.out.println("1. Agregar");
            System.out.println("2. Editar");
            System.out.println("3. Eliminar");
            System.out.println("4. Volver");
            op = leerOpcion(sc, 1, 4);
            if (op == 1) agregarConsumo(sc);
            else if (op == 2) editarConsumo(sc);
            else if (op == 3) eliminarConsumo(sc);
        } while (op != 4);
    }

    private static void agregarConsumo(Scanner sc) {
        if (cantConsumos >= MAX) {
            System.out.println("Error: capacidad maxima de 200 registros.");
            return;
        }
        System.out.println("1. Choripan\n2. Terremoto\n3. Cancelar");
        int tipo = leerOpcion(sc, 1, 3);
        if (tipo == 3) return;
        String nombre = elegirParticipante(sc);
        if (nombre == null) return;
        double valor1;
        double valor2 = 0;
        if (tipo == 1) {
            valor1 = leerPositivo(sc, "Largo (cm): ");
            valor2 = leerPositivo(sc, "Ancho (cm): ");
        } else {
            valor1 = leerPositivo(sc, "Litros: ");
        }
        String fecha = leerFecha(sc);
        consumos[cantConsumos] = new Consumo(tipo == 1 ? "Choripan" : "Terremoto", nombre, fecha, valor1, valor2);
        cantConsumos++;
        guardarConsumos();
        System.out.println("Registro agregado.");
    }

    private static int seleccionarConsumo(Scanner sc) {
        if (cantConsumos == 0) {
            System.out.println("No hay registros.");
            return -1;
        }
        System.out.println("1. Choripanes\n2. Terremotos\n3. Cancelar");
        int tipo = leerOpcion(sc, 1, 3);
        if (tipo == 3) return -1;
        String buscado = tipo == 1 ? "Choripan" : "Terremoto";
        int[] indices = new int[MAX];
        int total = 0;
        for (int i = 0; i < cantConsumos; i++) {
            if (consumos[i].getTipo().equals(buscado)) {
                indices[total] = i;
                total++;
                System.out.println(total + ". " + consumos[i].aLineaArchivo());
            }
        }
        if (total == 0) {
            System.out.println("No hay registros de ese tipo.");
            return -1;
        }
        System.out.println("0. Cancelar");
        int opcion = leerOpcion(sc, 0, total);
        return opcion == 0 ? -1 : indices[opcion - 1];
    }

    private static void editarConsumo(Scanner sc) {
        int index = seleccionarConsumo(sc);
        if (index == -1) return;
        Consumo c = consumos[index];
        System.out.println("Actual: " + c.aLineaArchivo());
        System.out.println("Deje el campo vacio para conservar su valor.");
        System.out.print("Nuevo consumidor [" + c.getConsumidor() + "]: ");
        String nuevo = sc.nextLine().trim();
        if (!nuevo.isEmpty()) {
            if (existeParticipante(nuevo)) {
                for (int i = 0; i < cantParticipantes; i++) {
                    if (participantes[i].getNombre().equalsIgnoreCase(nuevo)) {
                        c.setConsumidor(participantes[i].getNombre());
                        break;
                    }
                }
            } else {
                System.out.println("Participante no existente; se conserva el anterior.");
            }
        }
        System.out.print("Nueva fecha [" + c.getFecha() + "]: ");
        String fecha = sc.nextLine().trim();
        if (!fecha.isEmpty()) {
            if (Consumo.fechaValida(fecha)) c.setFecha(fecha);
            else System.out.println("Fecha invalida; se conserva la anterior.");
        }
        if (c.getTipo().equals("Choripan")) {
            c.setLargo(leerPositivoOpcional(sc, "Nuevo largo [" + c.getLargo() + "]: ", c.getLargo()));
            c.setAncho(leerPositivoOpcional(sc, "Nuevo ancho [" + c.getAncho() + "]: ", c.getAncho()));
        } else {
            c.setLitros(leerPositivoOpcional(sc, "Nuevos litros [" + c.getLitros() + "]: ", c.getLitros()));
        }
        guardarConsumos();
        System.out.println("Registro actualizado.");
    }

    private static double leerPositivoOpcional(Scanner sc, String pregunta, double anterior) {
        while (true) {
            System.out.print(pregunta);
            String texto = sc.nextLine().trim();
            if (texto.isEmpty()) return anterior;
            try {
                double valor = Double.parseDouble(texto);
                if (valor > 0 && !Double.isNaN(valor) && !Double.isInfinite(valor)) return valor;
            } catch (NumberFormatException e) { }
            System.out.println("Error: ingrese un numero mayor que cero, o ENTER para conservar.");
        }
    }

    private static void eliminarConsumo(Scanner sc) {
        int index = seleccionarConsumo(sc);
        if (index == -1) return;
        System.out.println("Eliminar: " + consumos[index].aLineaArchivo());
        System.out.print("Confirma (s/n): ");
        if (!sc.nextLine().trim().equalsIgnoreCase("s")) return;
        for (int i = index; i < cantConsumos - 1; i++) {
            consumos[i] = consumos[i + 1];
        }
        consumos[cantConsumos - 1] = null;
        cantConsumos--;
        guardarConsumos();
        System.out.println("Registro eliminado.");
    }

    private static void calcularMetricas(Scanner sc) {
        int op;
        do {
            System.out.println("\nMetricas");
            System.out.println("1. Choripanes totales");
            System.out.println("2. Terremotos totales");
            System.out.println("3. Choripanes por usuario");
            System.out.println("4. Terremotos por usuario");
            System.out.println("5. KCal por usuario");
            System.out.println("6. Dias ebrio por usuario");
            System.out.println("7. Volver");
            op = leerOpcion(sc, 1, 7);
            if (op == 1) {
                mostrarTotalPorTipo("Choripan");
            } else if (op == 2) {
                mostrarTotalPorTipo("Terremoto");
            } else if (op >= 3 && op <= 6) {
                mostrarMetricasPorUsuario(op);
            }

        } while (op != 7);
    }

    private static void mostrarTotalPorTipo(String tipo) {
        int total = 0;
        double litros = 0;
        for (int i = 0; i < cantConsumos; i++) {
            if (consumos[i].getTipo().equals(tipo)) {
                total++;
                if (tipo.equals("Terremoto")) litros += consumos[i].getLitros();
            }
        }
        System.out.println("Total de " + tipo + ": " + total);
        if (tipo.equals("Terremoto")) System.out.printf("Litros totales: %.2f%n", litros);
    }

    private static void mostrarMetricasPorUsuario(int metrica) {
        for (int p = 0; p < cantParticipantes; p++) {
            String nombre = participantes[p].getNombre();
            int choripanes = 0, terremotos = 0;
            double litros = 0, kcalChoripan = 0, kcalTerremoto = 0;
            for (int i = 0; i < cantConsumos; i++) {
                Consumo c = consumos[i];
                if (!c.getConsumidor().equalsIgnoreCase(nombre)) continue;
                if (c.getTipo().equals("Choripan")) {
                    choripanes++;
                    kcalChoripan += c.calcularKCal();
                } else {
                    terremotos++;
                    litros += c.getLitros();
                    kcalTerremoto += c.calcularKCal();
                }
            }
            if (metrica == 3) System.out.println(nombre + ": " + choripanes + " choripanes");
            else if (metrica == 4) System.out.printf("%s: %d terremotos, %.2f litros%n", nombre, terremotos, litros);
            else if (metrica == 5) System.out.printf("%s: %.2f (choripan) + %.2f (terremoto) = %.2f kcal%n", nombre, kcalChoripan, kcalTerremoto, kcalChoripan + kcalTerremoto);
            else {
                int dias = 0;
                for (int i = 0; i < cantConsumos; i++) {
                    Consumo actual = consumos[i];
                    if (!actual.getTipo().equals("Terremoto")) continue;
                    if (!actual.getConsumidor().equalsIgnoreCase(nombre)) continue;
                    boolean contado = false;
                    for (int j = 0; j < i; j++) {
                        Consumo anterior = consumos[j];
                        if (anterior.getTipo().equals("Terremoto") && anterior.getConsumidor().equalsIgnoreCase(nombre) && anterior.getFecha().equals(actual.getFecha())) {
                            contado = true;
                            break;
                        }
                    }
                    if (contado) continue;
                    double totalDia = 0;
                    for (int j = i; j < cantConsumos; j++) {
                        Consumo otro = consumos[j];
                        if (otro.getTipo().equals("Terremoto") && otro.getConsumidor().equalsIgnoreCase(nombre) && otro.getFecha().equals(actual.getFecha())) {
                            totalDia += otro.getLitros();
                        }
                    }
                    if (totalDia >= 2.0) {
                        dias++;
                        System.out.printf("  %s: %s (%.2f L)%n", nombre, actual.getFecha(), totalDia);
                    }
                }
                System.out.println(nombre + ": " + dias + " dias ebrio");
            }
        }
    }

    private static void cargarArchivos() {
        try {
            Scanner archP = new Scanner(new File("Participantes.txt"));
            while (archP.hasNextLine() && cantParticipantes < MAX) {
                String nombre = archP.nextLine().trim();
                if (!nombre.isEmpty() && !existeParticipante(nombre)) {
                    participantes[cantParticipantes++] = new Participante(nombre);
                }
            }
            archP.close();
        } catch (IOException e) {
            System.out.println("Advertencia: no se pudo abrir Participantes.txt: " + e.getMessage());
        }

        try {
            Scanner archC = new Scanner(new File("Consumido.txt"));
            while (archC.hasNextLine() && cantConsumos < MAX) {
                String linea = archC.nextLine().trim();
                if (linea.isEmpty()) continue;
                String[] p = linea.split(";", -1);
                try {
                    Consumo nuevo = null;
                    if (p.length == 5 && p[0].equalsIgnoreCase("Choripan")) {
                        nuevo = new Consumo(p[0], p[1], p[4], Double.parseDouble(p[2]), Double.parseDouble(p[3]));
                    } else if (p.length == 4 && p[0].equalsIgnoreCase("Terremoto")) {
                        nuevo = new Consumo(p[0], p[1], p[3], Double.parseDouble(p[2]), 0);
                    }
                    if (nuevo != null) {
                        if (!existeParticipante(nuevo.getConsumidor())) {
                            System.out.println("Se omite registro con participante desconocido: " + linea);
                        } else {
                            consumos[cantConsumos++] = nuevo;
                        }
                    } else {
                        System.out.println("Se omite linea mal formada: " + linea);
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Se omite linea invalida: " + linea);
                }
            }
            archC.close();
        } catch (IOException e) {
            System.out.println("Advertencia: no se pudo abrir Consumido.txt: " + e.getMessage());
        }
    }

    private static void guardarConsumos() {
        try {
            BufferedWriter escritor = new BufferedWriter(new FileWriter("Consumido.txt"));
            for (int i = 0; i < cantConsumos; i++) {
                escritor.write(consumos[i].aLineaArchivo());
                escritor.newLine();
            }
            escritor.close();
        } catch (IOException e) {
            System.out.println("Error al guardar Consumido.txt: " + e.getMessage());
        }
    }
}
