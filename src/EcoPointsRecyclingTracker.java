package src;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class EcoPointsRecyclingTracker {
    
    private static Map<Integer, Household> households = new HashMap<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        loadHouseholdsFromFile(); // Cargar datos al inicio, una sola vez
        
        boolean exit = true;
        while(exit){
            System.out.println("Seleccione una opción:");
            System.out.println("1. Registrar un nuevo hogar");
            System.out.println("2. Registrar un nuevo evento de reciclaje");
            System.out.println("3. Ver hogares registrados");
            System.out.println("4. Ver eventos de reciclaje de un hogar");
            System.out.println("5. Generar reportes");
            System.out.println("6. Guardar y salir");
            System.out.println("");

            int option = scanner.nextInt();
            scanner.nextLine();
                switch (option) {
                    case 1:
                        registerHousehold();
                        break;
                    case 2:
                        logRecyclingEvent();
                        break;
                    case 3:
                        displayHouseholds();
                        break;
                    case 4:
                        displayHouseholdEvents();
                        break;
                    case 5:
                        generateReports();
                        break;
                    case 6:
                        saveHouseholdsToFile();
                        exit = false;
                        break;
                    default:
                        System.out.println("Opción no válida. Por favor, intente de nuevo.");
                }
            }
        }

    private static void registerHousehold() {
        System.out.println("Ingrese ID del hogar:");
        int id = scanner.nextInt();
        scanner.nextLine(); 

        try {
            
            if(households.containsKey(id)) {
                System.out.println("El ID ya existe. Por favor, ingrese un ID único.");
                return;
            }

            System.out.println("Ingrese el nombre del hogar:");
            String nombre = scanner.nextLine().trim();

            System.out.println("Ingrese la dirección del hogar:");
            String direccion = scanner.nextLine().trim();

            Household household = new Household(id, nombre, direccion);

            households.put(id, household);
            System.out.println("Hogar registrado exitosamente el : " + household.getFechaRegistro());

        } catch (NumberFormatException e) {
            System.out.println("Error: El ID debe ser un número válido.");
            return;
        }
    }

    private static void  logRecyclingEvent() {
        System.out.println("Ingrese ID del hogar:");
        int id = scanner.nextInt();
        scanner.nextLine();

        Household household = households.get(id);

        if (household == null) {
            System.out.println("Hogar no encontrado. Por favor, registre el hogar primero.");
            return;
        }

        System.out.println("Ingrese el tipo de material reciclado: (plastico, vidrio, metal, papel)");
        String tipoMaterial = scanner.next().trim();
        scanner.nextLine();

        double peso = 0.0;

         while (true) {
            try {
                System.out.print("Ingresa peso en kilogramos: ");
                peso = Double.parseDouble(scanner.nextLine());  
              
                if (peso <= 0) throw new IllegalArgumentException();
                break; 
            }  catch (NumberFormatException e) {
                System.out.println("Peso invalido. Debe ser un número válido.");
            }  catch (IllegalArgumentException e) {
                System.out.println("Peso invalido. Debe ser un número positivo.");
            }
        }

        RecyclingEvent event = new RecyclingEvent(tipoMaterial, peso);
        household.addEvent(event);
        System.out.println("Evento de reciclaje registrado exitosamente. Puntos obtenidos: " + event.getEcoPuntos());
    }

    private static void displayHouseholds() {
        if (households.isEmpty()) {
            System.out.println("No hay hogares registrados.");
            return;
        }

        System.out.println("Hogares registrados:");
        households.values().forEach(System.out::println);
    }

    private static void displayHouseholdEvents() {
        System.out.println("Ingrese ID del hogar:");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea

        Household household = households.get(id);

        if (household == null) {
            System.out.println("Hogar no encontrado.");
            return;
        }

        if (household.getEventosReciclaje().isEmpty()) {
            System.out.println("No hay eventos de reciclaje registrados para este hogar.");
            return;
        }

        System.out.println("Eventos de reciclaje para el hogar " + household.getNombre() + ":");
        
        if (household.getEventosReciclaje().isEmpty()) {
            System.out.println("Eventos no registrados.");
        } else {
            for (RecyclingEvent e : household.getEventosReciclaje()) {
                System.out.println(e);
            }
            System.out.println("Total Weight: " + household.getTotalPeso() + " Kg");
            System.out.println("Total Points: " + household.getTotalEcoPuntos() + " pts");
        }
    }

    private static void generateReports() {
        if(households.isEmpty()) {
            System.out.println("No hay hogares registrados para generar reportes.");
            return;
        }

        Household top = null;
        for(Household h : households.values()) {
            if(top == null || h.getTotalEcoPuntos() > top.getTotalEcoPuntos()) {
                top = h;
            }

        }
        System.out.println("Hogar con más puntos: " + top.getNombre() + " con " + top.getTotalEcoPuntos() + " puntos.");
    
        double totalPeso = 0.0;
        for(Household h : households.values()) {
            totalPeso += h.getTotalPeso();

    }
        System.out.println("Peso total reciclado por todos los hogares: " + totalPeso + " Kg.");
    }

    private static void saveHouseholdsToFile() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("data/households.dat"))) {
            out.writeObject(households);
            System.out.println("Datos guardados exitosamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar los datos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    private static void loadHouseholdsFromFile() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream("data/households.dat"))) {
            households = (Map<Integer, Household>) in.readObject();
            System.out.println("Datos cargados exitosamente.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al cargar los datos: " + e.getMessage());
        }
    }
}
