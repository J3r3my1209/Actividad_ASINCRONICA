import java.util.Scanner;
1

public class SistemaOlimpiadas {
    private static Scanner sc = new Scanner(System.in);
    private static Olimpiada olimpiada = new Olimpiada("Olimpiadas Nacionales", 2025);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer
            switch (opcion) {
                case 1 -> registrarEvento();
                case 2 -> registrarAtleta();
                case 3 -> registrarEquipo();
                case 4 -> olimpiada.mostrarEventos();
                case 5 -> System.out.println("Programa finalizado.");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 5);
    }

    private static void mostrarMenu() {
        System.out.println("===== MENÚ OLIMPIADAS =====");
        System.out.println("1. Registrar evento");
        System.out.println("2. Registrar atleta");
        System.out.println("3. Registrar equipo");
        System.out.println("4. Mostrar información");
        System.out.println("5. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private static void registrarEvento() {
        System.out.print("Ingrese nombre del evento: ");
        String nombreEvento = sc.nextLine();
        Evento e = new Evento(nombreEvento);
        olimpiada.agregarEvento(e);
        System.out.println("Evento registrado correctamente.");
    }

    private static void registrarAtleta() {
        try {
            System.out.print("Nombre del atleta: ");
            String nombre = sc.nextLine();
            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();
            System.out.print("Disciplina: ");
            String disciplina = sc.nextLine();

            Atleta a = new Atleta(nombre, edad, disciplina);
            if (!olimpiada.getEventos().isEmpty()) {
                olimpiada.getEventos().get(0).agregarParticipante(a);
                System.out.println("Atleta registrado en el primer evento.");
            } else {
                System.out.println("Debe registrar un evento primero.");
            }
        } catch (DatosInvalidosException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void registrarEquipo() {
        try {
            System.out.print("Nombre del representante: ");
            String nombre = sc.nextLine();
            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();
            System.out.print("Nombre del equipo: ");
            String nombreEquipo = sc.nextLine();
            System.out.print("Número de integrantes: ");
            int integrantes = sc.nextInt();
            sc.nextLine();

            Equipo eq = new Equipo(nombre, edad, nombreEquipo, integrantes);
            if (!olimpiada.getEventos().isEmpty()) {
                olimpiada.getEventos().get(0).agregarParticipante(eq);
                System.out.println("Equipo registrado en el primer evento.");
            } else {
                System.out.println("Debe registrar un evento primero.");
            }
        } catch (DatosInvalidosException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
