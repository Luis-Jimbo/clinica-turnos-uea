import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ClinicaTurnos clinica = new ClinicaTurnos(20);
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- CLINICA TURNOS ---");
            System.out.println("1. Registrar turno");
            System.out.println("2. Atender siguiente turno");
            System.out.println("3. Listar turnos");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del paciente: ");
                    String paciente = sc.nextLine();
                    System.out.print("Especialidad: ");
                    String especialidad = sc.nextLine();
                    if (clinica.agregarTurno(paciente, especialidad)) {
                        System.out.println("Turno registrado.");
                    } else {
                        System.out.println("Capacidad llena.");
                    }
                    break;
                case 2:
                    if (clinica.atenderSiguiente()) {
                        System.out.println("Siguiente turno marcado como Atendido.");
                    } else {
                        System.out.println("No hay turnos pendientes.");
                    }
                    break;
                case 3:
                    clinica.mostrarTurnos();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }
        } while (opcion != 0);

        sc.close();
    }
}