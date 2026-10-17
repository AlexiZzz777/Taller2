package taller2;

import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

public class Main {
    // Arreglo fijo (maximo 200) y contador de registros
	
    public static Consumo[] consumos = new Consumo[200];
    public static int cantConsumos = 0;

    public static void main(String[] args) {
        cargarArchivos(); // Carga los datos guardados al abrir el programa
        menuPrincipal();
    }

    
    public static void menuPrincipal() {//menu
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        int opcion;

        do {
            System.out.println("\nMenu La Fonda del Papu");
            System.out.println("Registros cargados: " + cantConsumos);
            System.out.println("1. Ver registros");
            System.out.println("2. Actualizar registros");
            System.out.println("3. Calcular metricas");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");

            // Leer y convertir a numero sin que se caiga
            String input = sc.nextLine().trim();
            opcion = -1;
            if (!input.isEmpty()) {
                try { opcion = Integer.parseInt(input); } catch (Exception e) {}
            }

            switch (opcion) {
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
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Error: Opcion invalida.");
            }
        } while (!salir);
    }

    // registro
    public static void verRegistros(Scanner sc) {
        boolean volver = false;
        int op;

        do {
            System.out.println("\nVer Registros");
            System.out.println("1. Choripanes");
            System.out.println("2. Terremotos");
            System.out.println("3. Volver");
            System.out.print("Opcion: ");

            String input = sc.nextLine().trim();
            op = -1;
            if (!input.isEmpty()) {
                try { op = Integer.parseInt(input); } catch (Exception e) {}
            }

            switch (op) {
                case 1:
                    System.out.println("\nChoripanes:");
                    System.out.println("  #   Consumidor    Largo   Ancho   Fecha         KCal");
                    int contChoripanes = 0;
                    
                    // Buscar e imprimir solo los tipo Choripan
                    for (int i = 0; i < cantConsumos; i++) {
                        if (consumos[i].tipo.equals("Choripan")) {
                            Consumo c = consumos[i];
                            contChoripanes++;
                            System.out.printf("  %-3d %-13s %-5.0f cm %-5.0f cm %-12s %.2f\n", 
                                              i+1, c.consumidor, c.largo, c.ancho, c.fecha, c.calcularKCal());
                        }
                    }
                    System.out.println("Total: " + contChoripanes + " choripanes registrados");
                    break;

                case 2:
                    System.out.println("\nTerremotos:");
                    System.out.println("  #   Consumidor    Litros   Fecha         KCal");
                    int contTerremotos = 0;
                    double litrosTotales = 0;
                    
                    // Buscar e imprimir solo los tipo Terremoto
                    for (int i = 0; i < cantConsumos; i++) {
                        if (consumos[i].tipo.equals("Terremoto")) {
                            Consumo t = consumos[i];
                            contTerremotos++;
                            litrosTotales += t.litros;
                            System.out.printf("  %-3d %-13s %-6.2f L %-12s %.2f\n", 
                                              i+1, t.consumidor, t.litros, t.fecha, t.calcularKCal());
                        }
                    }
                    System.out.printf("Total: %d terremotos registrados (%.2f L)\n", contTerremotos, litrosTotales);
                    break;

                case 3:
                    volver = true;
                    break;

                default:
                    System.out.println("Error: Opcion invalida.");
            }
        } while (!volver);
    }

    // actualiza registro
    public static void actualizarRegistros(Scanner sc) {
        boolean volver = false;
        int op;

        do {
            System.out.println("\nActualizar Registros");
            System.out.println("1. Agregar");
            System.out.println("2. Editar");
            System.out.println("3. Eliminar");
            System.out.println("4. Volver");
            System.out.print("Opcion: ");

            String input = sc.nextLine().trim();
            op = -1;
            if (!input.isEmpty()) {
                try { op = Integer.parseInt(input); } catch (Exception e) {}
            }

            switch (op) {
                case 1:
                    // Verifica si la lista no esta llena
                    if (cantConsumos < 200) {
                        System.out.println("\nTipo de registro:\n1. Choripan\n2. Terremoto\n3. Cancelar");
                        System.out.print("Opcion: ");
                        String tipo = sc.nextLine().trim();
                        
                        if (tipo.equals("1")) {
                            System.out.print("Nombre: ");
                            String cons = sc.nextLine().trim();
                            System.out.print("Fecha (YYYY-MM-DD): ");
                            String fecha = sc.nextLine().trim();

                            if (!cons.isEmpty() && !fecha.isEmpty()) {
                                try {
                                    System.out.print("Largo (cm): ");
                                    double largo = Double.parseDouble(sc.nextLine().trim());
                                    System.out.print("Ancho (cm): ");
                                    double ancho = Double.parseDouble(sc.nextLine().trim());
                                    
                                    // Crear el Choripan en el arreglo
                                    consumos[cantConsumos] = new Consumo("Choripan", cons, fecha, largo, ancho);
                                    cantConsumos++;
                                    guardarArchivos();
                                    System.out.println("Agregado correctamente.");
                                } catch (Exception e) {
                                    System.out.println("Error: Numeros invalidos.");
                                }
                            }
                            
                        } else if (tipo.equals("2")) {
                            System.out.print("Nombre: ");
                            String cons = sc.nextLine().trim();
                            System.out.print("Fecha (YYYY-MM-DD): ");
                            String fecha = sc.nextLine().trim();

                            if (!cons.isEmpty() && !fecha.isEmpty()) {
                                try {
                                    System.out.print("Litros: ");
                                    double litros = Double.parseDouble(sc.nextLine().trim());
                                    
                                    // Crear el Terremoto en el arreglo
                                    consumos[cantConsumos] = new Consumo("Terremoto", cons, fecha, litros,0);
                                    cantConsumos++;
                                    guardarArchivos();
                                    System.out.println("Agregado correctamente.");
                                } catch (Exception e) {
                                    System.out.println("Error: Numeros invalidos.");
                                }
                            }
                        }
                    } else {
                        System.out.println("Error: arreglo lleno.");
                    }
                    break;

                case 2:
                case 3:
                    // Ambos empiezan pidiendo el numero de registro
                    System.out.print("Numero de registro a modificar/eliminar (0 para cancelar): ");
                    int index = -1;
                    try { index = Integer.parseInt(sc.nextLine().trim()) - 1; } catch (Exception e) {}

                    if (index >= 0 && index < cantConsumos) {
                        if (op == 3) { // ELIMINAR
                            System.out.print("Confirma eliminar? (s/n): ");
                            if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                                // Mueve los datos hacia la izquierda para tapar el registro borrado
                                for (int i = index; i < cantConsumos - 1; i++) {
                                    consumos[i] = consumos[i + 1];
                                }
                                consumos[cantConsumos - 1] = null;
                                cantConsumos--;
                                guardarArchivos();
                                System.out.println("Eliminado.");
                            }
                        } else { // editar
                            System.out.println("Deje vacio para mantener los datos actuales.");
                            System.out.print("Nuevo Nombre: ");
                            String cons = sc.nextLine().trim();
                            System.out.print("Nueva Fecha: ");
                            String fecha = sc.nextLine().trim();

                            if (!cons.isEmpty()) consumos[index].consumidor = cons;
                            if (!fecha.isEmpty()) consumos[index].fecha = fecha;

                            if (consumos[index].tipo.equals("Choripan")) {
                                try {
                                    System.out.print("Nuevo Largo (cm): ");
                                    String largo = sc.nextLine().trim();
                                    if (!largo.isEmpty()) consumos[index].largo = Double.parseDouble(largo);
                                    
                                    System.out.print("Nuevo Ancho (cm): ");
                                    String ancho = sc.nextLine().trim();
                                    if (!ancho.isEmpty()) consumos[index].ancho = Double.parseDouble(ancho);
                                } catch (Exception e) { System.out.println("Error numerico."); }
                            } else {
                                try {
                                    System.out.print("Nuevos Litros: ");
                                    String litros = sc.nextLine().trim();
                                    if (!litros.isEmpty()) consumos[index].litros = Double.parseDouble(litros);
                                } catch (Exception e) { System.out.println("Error numerico."); }
                            }
                            guardarArchivos();
                            System.out.println("Actualizado.");
                        }
                    } else if (index != -1) { 
                        System.out.println("Error: registro no existe.");
                    }
                    break;

                case 4:
                    volver = true;
                    break;

                default:
                    System.out.println("Error: Opcion invalida.");
            }
        } while (!volver);
    }

    //cacular metricas
    public static void calcularMetricas(Scanner sc) {
        boolean volver = false;
        int op;

        do {
            System.out.println("\nMetricas");
            System.out.println("1. Choripanes totales");
            System.out.println("2. Terremotos totales");
            System.out.println("3. KCal consumidas totales");
            System.out.println("7. Volver");
            System.out.print("Opcion: ");

            String input = sc.nextLine().trim();
            op = -1;
            if (!input.isEmpty()) {
                try { op = Integer.parseInt(input); } catch (Exception e) {}
            }

            switch (op) {
                case 1:
                    int totChoripanes = 0;
                    for (int i = 0; i < cantConsumos; i++) {
                        if (consumos[i].tipo.equals("Choripan")) {
                            totChoripanes++;
                        }
                    }
                    System.out.println("Total de choripanes: " + totChoripanes);
                    break;
                    
                case 2:
                    int totTerremotos = 0;
                    for (int i = 0; i < cantConsumos; i++) {
                        if (consumos[i].tipo.equals("Terremoto")) {
                            totTerremotos++;
                        }
                    }
                    System.out.println("Total de terremotos: " + totTerremotos);
                    break;
                    
                case 3:
                    double totalKcal = 0;
                    for (int i = 0; i < cantConsumos; i++) {
                        totalKcal += consumos[i].calcularKCal();
                    }
                    System.out.printf("Consumo total: %.2f kcal\n", totalKcal);
                    break;
                    
                case 7:
                    volver = true;
                    break;
                    
                default:
                    System.out.println("Opcion invalida.");
            }
        } while (!volver);
    }

    // carga archivo
    public static void cargarArchivos() {
        try {
            Scanner lector = new Scanner(new File("Consumido.txt"));
            while (lector.hasNextLine() && cantConsumos < 200) {
                String linea = lector.nextLine();
                String[] partes = linea.split(","); // Separa los datos por comas
                
                // Si la linea es de Choripan
                if (partes[0].equals("Choripan") && partes.length == 5) {
                    consumos[cantConsumos] = new Consumo(partes[0], partes[1], partes[2],Double.parseDouble(partes[3]), Double.parseDouble(partes[4]));
                    cantConsumos++;
                // Si la linea es de Terremoto
                } else if (partes[0].equals("Terremoto") && partes.length == 4) {
                    consumos[cantConsumos] = new Consumo(partes[0], partes[1], partes[2],Double.parseDouble(partes[3]),0);
                    cantConsumos++;
                }
            }
            lector.close();
        } catch (Exception e) {
            // Si el archivo no existe al principio, no hace nada
        }
    }

    //guarda los datos nuevos 
    public static void guardarArchivos() {
        try {
            PrintWriter escritor = new PrintWriter(new File("Consumido.txt"));
            for (int i = 0; i < cantConsumos; i++) {
                Consumo c = consumos[i];
                if (c.tipo.equals("Choripan")) {
                    escritor.println(c.tipo + "," + c.consumidor + "," + c.fecha + "," + c.largo + "," + c.ancho);
                } else {
                    escritor.println(c.tipo + "," + c.consumidor + "," + c.fecha + "," + c.litros);
                }
            }
            escritor.close();
        } catch (Exception e) {
            System.out.println("Error al guardar en el archivo txt.");
        }
    }
}