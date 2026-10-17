package taller2;

//Diego Cortes - 22.376.295-6 - ICCI
//juan castillo -22.307.571-1 - ICCi

import java.util.Scanner;
import java.io.File;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.IOException;

public class Main {
    //listas manuales
    static Consumo[] consumos = new Consumo[200];
    static int cantConsumos = 0;
    static Participante[] participantes = new Participante[200];
    static int cantParticipantes = 0;

    public static void main(String[] args) {
        //funciones para menu y lectura de archivos
        cargarArchivos();
        Scanner sc = new Scanner(System.in);
        menuPrincipal(sc);
    }

    public static void menuPrincipal(Scanner sc) { //menu principal
        boolean salir = false;
        do {
            System.out.println("\nMenu La Fonda del Papu");
            System.out.println("Consumos: " + cantConsumos + " | Participantes: " + cantParticipantes);
            System.out.println("1. Ver registros");
            System.out.println("2. Actualizar registros");
            System.out.println("3. Calcular metricas");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");
            int op = -1;
            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) { }
            switch (op) {
                case 1: 
                    verRegistros(sc); 
                    break;
                case 2: 
                    actualizarRegistros(sc); 
                    break;
                case 3: 
                    calcularMetricas(sc); 
                    break;
                case 4: 
                    salir = true; 
                    System.out.println("Saliendo..."); 
                    break;
                default: 
                    System.out.println("Opcion invalida.");
            }
        } while (!salir);
    }

    public static void verRegistros(Scanner sc) { //registros
        boolean volver = false;
        do {
            System.out.println("\nVer Registros");
            System.out.println("1. Choripanes");
            System.out.println("2. Terremotos");
            System.out.println("3. Volver");
            System.out.print("Opcion: ");
            int op = -1;
            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) { }
            switch (op) {
                case 1: 
                    mostrarConsumos("Choripan"); 
                    break;
                case 2: 
                    mostrarConsumos("Terremoto"); 
                    break;
                case 3: 
                    volver = true; 
                    break;
                default: 
                    System.out.println("Opcion invalida.");
            }
        } while (!volver);
    }
//ver el consumo general
    public static void mostrarConsumos(String tipo) {
        int cantidad = 0;
        double litrosTotales = 0;
        System.out.println("\n" + tipo + ":");
        for (int i = 0; i < cantConsumos; i++) {
            Consumo c = consumos[i];
            if (c.getTipo().equals(tipo)) {
                cantidad++;
                if (tipo.equals("Choripan")) {
                    System.out.println((i + 1) + ". " + c.getConsumidor() + " " + c.getLargo() + " cm x " + c.getAncho() + " cm " + c.getFecha() + " " + c.calcularKCal() + " kcal");
                } else {
                    litrosTotales += c.getLitros();
                    System.out.println((i + 1) + ". " + c.getConsumidor() + " " + c.getLitros() + " L " + c.getFecha() + " " + c.calcularKCal() + " kcal");
                }
            }
        }
        System.out.println("Total: " + cantidad);
        if (tipo.equals("Terremoto")) System.out.println("Litros: " + litrosTotales);
    }

    public static void actualizarRegistros(Scanner sc) { //actualiza registros
        boolean volver = false;
        do {
            System.out.println("\nActualizar Registros");
            System.out.println("1. Agregar");
            System.out.println("2. Editar");
            System.out.println("3. Eliminar");
            System.out.println("4. Volver");
            System.out.print("Opcion: ");
            int op = -1;
            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) { }
            switch (op) {
                case 1: 
                    agregarConsumo(sc); 
                    break;
                case 2: 
                    editarConsumo(sc); 
                    break;
                case 3:     
                    eliminarConsumo(sc);
                    break;
                case 4: 
                    volver = true; 
                    break;
                default: 
                    System.out.println("Opcion invalida.");
            }
        } while (!volver);
    }

    public static void agregarConsumo(Scanner sc) {
        if (cantConsumos == 200) {
            System.out.println("No queda espacio para agregar consumos.");
            return;
        }
        System.out.println("1. Choripan");
        System.out.println("2. Terremoto");
        System.out.println("3. Cancelar");
        System.out.print("Opcion: ");

        String tipo = sc.nextLine().trim();

        if (tipo.equals("3")) return;

        System.out.print("Consumidor: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Fecha (AAAA-MM-DD): ");
        String fecha = sc.nextLine().trim();
        try {
            if (tipo.equals("1")) {
                System.out.print("Largo: ");
                double largo = Double.parseDouble(sc.nextLine().trim());
                System.out.print("Ancho: ");
                double ancho = Double.parseDouble(sc.nextLine().trim());
                consumos[cantConsumos] = new Consumo("Choripan", nombre, fecha, largo, ancho);
            } else {
                System.out.print("Litros: ");
                double litros = Double.parseDouble(sc.nextLine().trim());
                consumos[cantConsumos] = new Consumo("Terremoto", nombre, fecha, litros, 0);
            }
            cantConsumos++;
            guardarConsumos();
            System.out.println("Agregado.");
        } catch (IllegalArgumentException e) {
            System.out.println("Datos invalidos. No se agrego el registro.");
        }
    }

    public static int seleccionarConsumo(Scanner sc) {
        if (cantConsumos == 0) {
            System.out.println("No hay registros.");
            return -1;
        }
        System.out.println("1. Choripan");
        System.out.println("2. Terremoto");
        System.out.println("3. Cancelar");
        System.out.print("Opcion: ");
        String tipo = sc.nextLine().trim();
        if (tipo.equals("3")) return -1;
        String buscado;

        if (tipo.equals("1")) buscado = "Choripan";
        else if (tipo.equals("2")) buscado = "Terremoto";

        else {
            System.out.println("Opcion invalida.");
            return -1;
        }
        int[] indices = new int[200];
        int total = 0;
        for (int i = 0; i < cantConsumos; i++) {
            if (consumos[i].getTipo().equals(buscado)) {
                indices[total] = i;
                total++;
                System.out.println(total + ". " + consumos[i].aLineaArchivo());
            }
        }
        if (total == 0) {
            System.out.println("No hay consumos de ese tipo.");
            return -1;
        }
        System.out.print("Numero (0 para cancelar): ");
        try {
            int numero = Integer.parseInt(sc.nextLine().trim());
            if (numero == 0) return -1;
            if (numero >= 1 && numero <= total) return indices[numero - 1];
        } catch (NumberFormatException e) { 

        }
        System.out.println("Numero invalido.");
        return -1;
    }

    public static void editarConsumo(Scanner sc) {//editar el arch de consumo
        int index = seleccionarConsumo(sc);
        if (index == -1) return;
        Consumo c = consumos[index];
        System.out.println("Deje vacio para no cambiar el dato.");
        System.out.print("Nuevo consumidor: ");
        String nombre = sc.nextLine().trim();
        System.out.print("Nueva fecha: ");
        String fecha = sc.nextLine().trim();
        try {
            if (!nombre.isEmpty()) c.setConsumidor(nombre);
            if (!fecha.isEmpty()) c.setFecha(fecha);

            if (c.getTipo().equals("Choripan")) {
                System.out.print("Nuevo largo: ");
                String largo = sc.nextLine().trim();
                if (!largo.isEmpty()) c.setLargo(Double.parseDouble(largo));
                System.out.print("Nuevo ancho: ");
                String ancho = sc.nextLine().trim();
                if (!ancho.isEmpty()) c.setAncho(Double.parseDouble(ancho));
            } else {
                System.out.print("Nuevos litros: ");
                String litros = sc.nextLine().trim();
                if (!litros.isEmpty()) c.setLitros(Double.parseDouble(litros));
            }
            guardarConsumos();
            System.out.println("Actualizado.");
        } catch (IllegalArgumentException e) {
            System.out.println("Dato invalido.");
        }
    }

    public static void eliminarConsumo(Scanner sc) {
        int index = seleccionarConsumo(sc);
        if (index == -1) return;
        System.out.print("Confirma eliminar (s/n): ");
        if (!sc.nextLine().trim().equalsIgnoreCase("s")) return;
        for (int i = index; i < cantConsumos - 1; i++) {
            consumos[i] = consumos[i + 1];
        }
        consumos[cantConsumos - 1] = null;
        cantConsumos--;
        guardarConsumos();
        System.out.println("Eliminado.");
    }

    public static void calcularMetricas(Scanner sc) {//metricas
        boolean volver = false;
        do {
            System.out.println("\nMetricas");
            System.out.println("1. Choripanes totales");
            System.out.println("2. Terremotos totales");
            System.out.println("3. Choripanes por usuario");
            System.out.println("4. Terremotos por usuario");
            System.out.println("5. KCal por usuario");
            System.out.println("6. Dias ebrio por usuario");
            System.out.println("7. Volver");
            System.out.print("Opcion: ");
            int op = -1;
            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) { }
            switch (op) {
                case 1: 
                    mostrarTotalPorTipo("Choripan"); 
                    break;
                case 2: 
                    mostrarTotalPorTipo("Terremoto"); 
                    break;
                case 3: 
                    mostrarMetricasPorUsuario(3); 
                    break;
                case 4: 
                    mostrarMetricasPorUsuario(4); 
                    break;
                case 5: 
                    mostrarMetricasPorUsuario(5); 
                    break;
                case 6: 
                    mostrarMetricasPorUsuario(6); 
                    break;
                case 7: 
                    volver = true; 
                    break;
                default: 
                    System.out.println("Opcion invalida.");
            }
        } while (!volver);
    }

    public static void mostrarTotalPorTipo(String tipo) {
        int cantidad = 0;
        double litros = 0;
        for (int i = 0; i < cantConsumos; i++) {
            if (consumos[i].getTipo().equals(tipo)) {
                cantidad++;
                if (tipo.equals("Terremoto")) litros += consumos[i].getLitros();
            }
        }
        System.out.println("Total de " + tipo + ": " + cantidad);
        if (tipo.equals("Terremoto")) System.out.println("Litros: " + litros);
    }

    public static void mostrarMetricasPorUsuario(int opcion) {
        for (int p = 0; p < cantParticipantes; p++) {
            String nombre = participantes[p].getNombre();
            int choripanes = 0;
            int terremotos = 0;
            double litros = 0;
            double kcalChori = 0;
            double kcalTerre = 0;
            for (int i = 0; i < cantConsumos; i++) {
                Consumo c = consumos[i];
                if (c.getConsumidor().equalsIgnoreCase(nombre)) {
                    if (c.getTipo().equals("Choripan")) {
                        choripanes++;
                        kcalChori += c.calcularKCal();
                    } else {
                        terremotos++;
                        litros += c.getLitros();
                        kcalTerre += c.calcularKCal();
                    }
                }
            }
            if (opcion == 3) {
                System.out.println(nombre + ": " + choripanes + " choripanes");
            }if (opcion == 4) {
                System.out.println(nombre + ": " + terremotos + " terremotos, " + litros + " litros");
            }if (opcion == 5){
                System.out.println(nombre + ": " + (kcalChori + kcalTerre) + " kcal");
            }if (opcion == 6) {
                int dias = 0;
                for (int i = 0; i < cantConsumos; i++) {
                    Consumo c = consumos[i];
                    if (c.getTipo().equals("Terremoto") && c.getConsumidor().equalsIgnoreCase(nombre)) {
                        boolean repetida = false;
                        for (int j = 0; j < i; j++) {
                            if (consumos[j].getTipo().equals("Terremoto") && consumos[j].getConsumidor().equalsIgnoreCase(nombre)) {
                                repetida = true;
                            }
                        }
                        if (!repetida) {
                            double totalDia = 0;
                            for (int j = i; j < cantConsumos; j++) {
                                if (consumos[j].getTipo().equals("Terremoto") && consumos[j].getConsumidor().equalsIgnoreCase(nombre)) {
                                    totalDia += consumos[j].getLitros();
                                }
                            }
                            if (totalDia >= 2) dias++;
                        }
                    }
                }
                System.out.println(nombre + ": " + dias + " dias ebrio");
            }
        }
    }

    public static void cargarArchivos() {//abrir archivos y cargarlos 
        try {
            Scanner archP = new Scanner(new File("Participantes.txt"));
            while (archP.hasNextLine() && cantParticipantes < 200) {
                String nombre = archP.nextLine().trim();
                if (!nombre.isEmpty()) {
                    participantes[cantParticipantes] = new Participante(nombre);
                    cantParticipantes++;
                }
            }
            archP.close();
        } catch (IOException e) {
            System.out.println("No se encontro Participantes.txt");
        }
        try {
            Scanner archC = new Scanner(new File("Consumido.txt"));
            while (archC.hasNextLine() && cantConsumos < 200) {
                String linea = archC.nextLine().trim();
                String[] datos = linea.split(";");
                try {
                    if (datos.length == 5) {
                        if (datos[0].equals("Choripan")) {
                            consumos[cantConsumos] = new Consumo(datos[0], datos[1], datos[4], Double.parseDouble(datos[2]), Double.parseDouble(datos[3]));
                            cantConsumos++;
                        }
                    } else if (datos.length == 4) {
                        if (datos[0].equals("Terremoto")) {
                            consumos[cantConsumos] = new Consumo(datos[0], datos[1], datos[3], Double.parseDouble(datos[2]), 0);
                            cantConsumos++;
                        }
                    }
                } catch (IllegalArgumentException e) {
                    System.out.println("Registro invalido, se omite.");
                }
            }
            archC.close();
        } catch (IOException e) {
            System.out.println("No se encontro Consumido.txt");
        }
    }

    public static void guardarConsumos() {//actuliza el archivo con los datos agregados 
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("Consumido.txt"));
            for (int i = 0; i < cantConsumos; i++) {
                bw.write(consumos[i].aLineaArchivo());
                bw.newLine();
            }
            bw.close();
        } catch (IOException e) {
            System.out.println("Error al guardar Consumido.txt");
        }
    }
}
