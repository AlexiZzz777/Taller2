package taller2;

import java.util.Scanner;
import java.io.File;
import java.io.PrintWriter;

public class Main {
	
	//listas manuelaes
	
    public static Consumo[] consumos = new Consumo[200];
    public static int cantConsumos = 0;

    public static Participante[] participantes = new Participante[200];
    public static int cantParticipantes = 0;

    public static void main(String[] args) {
    	//funciones para menu y lectura de archivos
        cargarArchivos(); 
        menuPrincipal();
    }

    public static void menuPrincipal() {//menu principal
        Scanner sc = new Scanner(System.in);
        boolean salir = false;
        int opcion;

        do {
            System.out.println("\nMenu La Fonda del Papu");
            System.out.println("Consumos: " + cantConsumos + " | Participantes: " + cantParticipantes);
            System.out.println("1. Ver registros");
            System.out.println("2. Actualizar registros");
            System.out.println("3. Calcular metricas");
            System.out.println("4. Salir");
            System.out.print("Opcion: ");

            String input = sc.nextLine().trim();
            opcion = -1;
            if (!input.isEmpty()) {//Control de error para 
                try { 
                	opcion = Integer.parseInt(input); 
                } catch (Exception e) {
                	
                }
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
                    System.out.println("Saliendo...");
                    break;
                default: System.out.println("Error: Opcion invalida.");
            }
        } while (!salir);
    }
    

    public static void verRegistros(Scanner sc) {//registros
        boolean volver = false;
        int op;

        do {//menu de registros
            System.out.println("Ver Registros");
            System.out.println("1. Choripanes");
            System.out.println("2. Terremotos");
            System.out.println("3. Participantes"); 
            System.out.println("4. Volver");
            System.out.print("Opcion: ");

            String input = sc.nextLine().trim();
            op = -1;
            if (!input.isEmpty()) {//control de errores 
                try { 
                	op = Integer.parseInt(input); 
                	} catch (Exception e) {
                		
                	}
            }

            switch (op) {
                case 1:
                    System.out.println("Choripanes:");
                    System.out.println("  #   Consumidor    Largo   Ancho   Fecha         KCal");
                    int contChori = 0;
                    for (int i = 0; i < cantConsumos; i++) {
                        if (consumos[i].tipo.equals("Choripan")) {
                            Consumo c = consumos[i];
                            contChori++;
                            System.out.println("  " + (i+1) + "   " + c.consumidor + "   " + c.largo + " cm   " + c.ancho + " cm   " + c.fecha + "   " + c.calcularKCal());
                        }
                    }
                    System.out.println("Total: " + contChori + " choripanes");
                    break;

                case 2:
                    System.out.println("Terremotos:");
                    System.out.println("  #   Consumidor    Litros   Fecha         KCal");
                    int contTerre = 0;
                    double litrosTotales = 0;
                    for (int i = 0; i < cantConsumos; i++) {
                        if (consumos[i].tipo.equals("Terremoto")) {
                            Consumo t = consumos[i];
                            contTerre++;
                            litrosTotales += t.litros;
                            System.out.println("  " + (i+1) + "   " + t.consumidor + "   " + t.litros + " L   " + t.fecha + "   " + t.calcularKCal());
                        }
                    }
                    System.out.println("Total: " + contTerre + " terremotos registrados (" + litrosTotales + " L)");
                    break;

                case 3:
                    System.out.println("Participantes registrados:");
                    System.out.println("  #   Nombre");
                    for (int i = 0; i < cantParticipantes; i++) {
                        System.out.println("  " + (i+1) + "   " + participantes[i].nombre);
                    }
                    System.out.println("Total: " + cantParticipantes + " participantes");
                    break;

                case 4: 
                	volver = true; 
                	break;
                default: 
                	System.out.println("Error: Opcion invalida.");
            }
        } while (!volver);
    }

    
    //actualiza registros
    public static void actualizarRegistros(Scanner sc) {
        boolean volver = false;
        int op;

        do { // menu de actualizar registro
            System.out.println("\nActualizar Registros");
            System.out.println("1. Agregar");
            System.out.println("2. Editar consumo");
            System.out.println("3. Eliminar consumo");
            System.out.println("4. Volver");
            System.out.print("Opcion: ");

            String input = sc.nextLine().trim();
            op = -1;
            if (!input.isEmpty()) { // control de errores
                try { 
                    op = Integer.parseInt(input); 
                } catch (Exception e) {
                        
                }
            }

            switch (op) {
                case 1:
                    System.out.println("\nQue desea agregar?");
                    System.out.println("1. Choripan");
                    System.out.println("2. Terremoto");
                    System.out.println("3. Participante");
                    System.out.println("4. Cancelar");
                    System.out.print("Opcion: ");
                    String tipo = sc.nextLine().trim();
                    
                    if (tipo.equals("1")) {
                        if (cantConsumos < 200) {
                            System.out.print("Nombre consumidor: ");
                            String cons = sc.nextLine().trim();
                            System.out.print("Fecha (YYYY-MM-DD): ");
                            String fecha = sc.nextLine().trim();

                            if (!cons.isEmpty() && !fecha.isEmpty()) {
                                try {
                                    System.out.print("Largo (cm): ");
                                    double largo = Double.parseDouble(sc.nextLine().trim());
                                    System.out.print("Ancho (cm): ");
                                    double ancho = Double.parseDouble(sc.nextLine().trim());
                                    
                                    consumos[cantConsumos] = new Consumo("Choripan", cons, fecha, largo, ancho);
                                    cantConsumos++;
                                    guardarArchivos();
                                    System.out.println("Agregado.");
                                } catch (Exception e) { 
                                    System.out.println("Error numerico."); 
                                }
                            }
                        } else {
                            System.out.println("Error: lista de consumos llena.");
                        }
                        
                    } else if (tipo.equals("2")) {
                        if (cantConsumos < 200) {
                            System.out.print("Nombre consumidor: ");
                            String cons = sc.nextLine().trim();
                            System.out.print("Fecha (YYYY-MM-DD): ");
                            String fecha = sc.nextLine().trim();

                            if (!cons.isEmpty() && !fecha.isEmpty()) {
                                try {
                                    System.out.print("Litros: ");
                                    double litros = Double.parseDouble(sc.nextLine().trim());
                                    
                                    consumos[cantConsumos] = new Consumo("Terremoto", cons, fecha, litros, 0);
                                    cantConsumos++;
                                    guardarArchivos();
                                    System.out.println("Agregado.");
                                } catch (Exception e) { 
                                    System.out.println("Error numerico."); 
                                }
                            }
                        } else {
                            System.out.println("Error: lista de consumos llena.");
                        }
                        
                    } else if (tipo.equals("3")) {
                        if (cantParticipantes < 200) {
                            System.out.print("Nombre del participante: ");
                            String nombre = sc.nextLine().trim();
                            
                            if (!nombre.isEmpty()) {
                                participantes[cantParticipantes] = new Participante(nombre);
                                cantParticipantes++;
                                guardarArchivos();
                                System.out.println("Participante agregado.");
                            } else {
                                System.out.println("Error: El nombre no puede estar vacio.");
                            }
                        } else {
                            System.out.println("Error: lista de participantes llena.");
                        }
                        
                    } else if (tipo.equals("4")) {
                        //No hace nada sale del switch y vuelve al menu
                        
                    } else {
                        System.out.println("Error: Opcion invalida.");
                    }
                    break;

                case 2:
                	//pasa directo al 3 donde se hacen las 2 funciones
                case 3:
                    System.out.print("Numero de consumo a modificar/eliminar (0 para cancelar): ");
                    int index = -1;
                    try { index = Integer.parseInt(sc.nextLine().trim()) - 1; } catch (Exception e) {}

                    if (index >= 0 && index < cantConsumos) {
                        if (op == 3) { 
                            System.out.print("Confirma eliminar? (s/n): ");
                            if (sc.nextLine().trim().equalsIgnoreCase("s")) {
                                for (int i = index; i < cantConsumos - 1; i++) {
                                    consumos[i] = consumos[i + 1];
                                }
                                consumos[cantConsumos - 1] = null;
                                cantConsumos--;
                                guardarArchivos();
                                System.out.println("Eliminado.");
                            }
                        } else { 
                            System.out.println("Deje vacio para no cambiar el dato.");
                            System.out.print("Nuevo Nombre: ");
                            String cons = sc.nextLine().trim();
                            System.out.print("Nueva Fecha: ");
                            String fecha = sc.nextLine().trim();

                            if (!cons.isEmpty()) consumos[index].consumidor = cons;
                            if (!fecha.isEmpty()) consumos[index].fecha = fecha;

                            if (consumos[index].tipo.equals("Choripan")) {
                                try {
                                    System.out.print("Nuevo Largo: ");
                                    String largo = sc.nextLine().trim();
                                    if (!largo.isEmpty()) consumos[index].largo = Double.parseDouble(largo);
                                    
                                    System.out.print("Nuevo Ancho: ");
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
                        System.out.println("Error: consumo no existe.");
                    }
                    break;

                case 4: volver = true; break;
                default: System.out.println("Error: Opcion invalida.");
            }
        } while (!volver);
    }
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
                    System.out.println("Consumo total: " + totalKcal + " kcal");
                    break;
                    
                case 7: volver = true; break;
                default: System.out.println("Opcion invalida.");
            }
        } while (!volver);
    }

    public static void cargarArchivos() {
        try {
            Scanner archC = new Scanner(new File("Consumido.txt"));
            while (archC.hasNextLine() && cantConsumos < 200) {
                String linea = archC.nextLine();
                String[] p = linea.split(","); 
                if (p[0].equals("Choripan") && p.length == 5) {
                    consumos[cantConsumos] = new Consumo(p[0], p[1], p[2], Double.parseDouble(p[3]), Double.parseDouble(p[4]));
                    cantConsumos++;
                } else if (p[0].equals("Terremoto") && p.length == 4) {
                    consumos[cantConsumos] = new Consumo(p[0], p[1], p[2], Double.parseDouble(p[3]), 0);
                    cantConsumos++;
                }
            }
            archC.close();
        } catch (Exception e) {}

        try {
            Scanner archP = new Scanner(new File("Participantes.txt"));
            while (archP.hasNextLine() && cantParticipantes < 200) {
                String linea = archP.nextLine().trim();
                if (!linea.isEmpty()) {
                    participantes[cantParticipantes] = new Participante(linea);
                    cantParticipantes++;
                }
            }
            archP.close();
        } catch (Exception e) {}
    }

    public static void guardarArchivos() {
        try {
            PrintWriter sobreArchivoC = new PrintWriter(new File("Consumido.txt"));
            for (int i = 0; i < cantConsumos; i++) {
                Consumo c = consumos[i];
                if (c.tipo.equals("Choripan")) {
                	sobreArchivoC.println(c.tipo + "," + c.consumidor + "," + c.fecha + "," + c.largo + "," + c.ancho);
                } else {
                	sobreArchivoC.println(c.tipo + "," + c.consumidor + "," + c.fecha + "," + c.litros);
                }
            }
            sobreArchivoC.close();
        } catch (Exception e) {}

        try {
            PrintWriter sobreArchivoP = new PrintWriter(new File("Participantes.txt"));
            for (int i = 0; i < cantParticipantes; i++) {
            	sobreArchivoP.println(participantes[i].nombre);
            }
            sobreArchivoP.close();
        } catch (Exception e) {}
    }
}