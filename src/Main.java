import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        List<Paciente> listaPacientes = new ArrayList<>();

        int opcion;

        do {
            System.out.println("""
                             MENU
                   
                      1. Crear paciente
                      2. Buscar paciente
                      3. Modificar edad
                      4. Modificar peso
                      5. Modificar presión
                      6. Cambiar estado
                      7. Mostrar información
                      8. Salir
                      Seleccione opción:
                    """);;
            opcion = teclado.nextInt();
            teclado.nextLine();
            switch (opcion) {

                case 1: // Crear paciente
                    System.out.print("Nombre: ");
                    String nombre = teclado.nextLine();

                    System.out.print("Edad: ");
                    int edad = teclado.nextInt();

                    System.out.print("Peso: ");
                    double peso = teclado.nextDouble();

                    System.out.print("Presión: ");
                    double presion = teclado.nextDouble();

                    Paciente nuevo = new Paciente(nombre, edad, peso, presion, true);
                    listaPacientes.add(nuevo);

                    System.out.println("Paciente creado correctamente.");
                    nuevo.mostrarHistoriaClinica();
                    break;

                case 2: // Buscar paciente
                    System.out.print("Ingrese nombre a buscar: ");
                    String buscar = teclado.nextLine();

                    for (Paciente p : listaPacientes) {
                        if (p.getNombre().equalsIgnoreCase(buscar)) {
                            p.mostrarHistoriaClinica();
                        }
                    }
                    break;

                case 3: // Modificar edad
                    System.out.print("Nombre del paciente: ");
                    String nomEdad = teclado.nextLine();

                    for (Paciente p : listaPacientes) {
                        if (p.getNombre().equalsIgnoreCase(nomEdad)) {
                            System.out.println("ANTES:");
                            p.mostrarHistoriaClinica();

                            p.cumplirAños();

                            System.out.println("DESPUÉS:");
                            p.mostrarHistoriaClinica();
                        }
                    }
                    break;

                case 4: // Modificar peso
                    System.out.print("Nombre del paciente: ");
                    String nomPeso = teclado.nextLine();

                    for (Paciente p : listaPacientes) {
                        if (p.getNombre().equalsIgnoreCase(nomPeso)) {

                            System.out.println("ANTES:");
                            p.mostrarHistoriaClinica();

                            System.out.print("1. Aumentar  2. Disminuir: ");
                            int opPeso = teclado.nextInt();

                            System.out.print("Cantidad: ");
                            double cant = teclado.nextDouble();

                            if (opPeso == 1)
                                p.Alimentar(cant);
                            else
                                p.disminuirPeso(cant);

                            System.out.println("DESPUÉS:");
                            p.mostrarHistoriaClinica();
                        }
                    }
                    break;

                case 5: // Modificar presión
                    System.out.print("Nombre del paciente: ");
                    String nomPresion = teclado.nextLine();

                    for (Paciente p : listaPacientes) {
                        if (p.getNombre().equalsIgnoreCase(nomPresion)) {

                            System.out.println("ANTES:");
                            p.mostrarHistoriaClinica();

                            System.out.print("1. Subir  2. Bajar: ");
                            int opPresion = teclado.nextInt();

                            System.out.print("Valor: ");
                            double valor = teclado.nextDouble();

                            if (opPresion == 1)
                                p.subirPresion(valor);
                            else
                                p.bajarPresion(valor);

                            System.out.println("DESPUÉS:");
                            p.mostrarHistoriaClinica();
                        }
                    }
                    break;

                case 6: // Cambiar estado
                    System.out.print("Nombre del paciente: ");
                    String nomEstado = teclado.nextLine();

                    for (Paciente p : listaPacientes) {
                        if (p.getNombre().equalsIgnoreCase(nomEstado)) {

                            System.out.println("ANTES:");
                            p.mostrarHistoriaClinica();

                            if (p.isEstable())
                                p.empeorarEstado();
                            else
                                p.mejorarEstado();

                            System.out.println("DESPUÉS:");
                            p.mostrarHistoriaClinica();
                        }
                    }
                    break;

                case 7: // Mostrar todos
                    for (Paciente p : listaPacientes) {
                        p.mostrarHistoriaClinica();
                    }
                    break;

                case 8:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opción inválida");
            }

        } while (opcion != 8);

        teclado.close();
    }
}