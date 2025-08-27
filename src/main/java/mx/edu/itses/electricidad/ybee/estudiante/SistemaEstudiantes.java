package mx.edu.itses.electricidad.ybee.estudiante;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaEstudiantes {

    private static ArrayList<Estudiante> listaEstudiantes = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;

        do {
            mostrarMenu();
            try {
                opcion = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                switch (opcion) {
                    case 1:
                        agregarEstudiante();
                        break;
                    case 2:
                        eliminarEstudiante();
                        break;
                    case 3:
                        buscarEstudiante();
                        break;
                    case 4:
                        listarEstudiantesPorCarrera();
                        break;
                    case 5:
                        calcularPromedioEdad();
                        break;
                    case 6:
                        actualizarInformacion();
                        break;
                    case 7:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida. Inténtalo de nuevo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                scanner.nextLine(); // Limpiar el buffer del scanner
                opcion = 0;
            }
        } while (opcion != 7);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Sistema de Gestión de Estudiantes ---");
        System.out.println("1. Agregar estudiante");
        System.out.println("2. Eliminar estudiante");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Listar estudiantes por carrera");
        System.out.println("5. Calcular promedio de edad");
        System.out.println("6. Actualizar información de estudiante");
        System.out.println("7. Salir");
        System.out.print("Elige una opción: ");
    }

    private static void agregarEstudiante() {
        System.out.println("\n--- Agregar Estudiante ---");
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Apellido: ");
        String apellido = scanner.nextLine();
        int edad = -1;
        while (edad <= 0) {
            try {
                System.out.print("Edad: ");
                edad = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea
                if (edad <= 0) {
                    System.out.println("La edad debe ser un número positivo.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número para la edad.");
                scanner.nextLine(); // Limpiar el buffer
                edad = -1;
            }
        }
        System.out.print("Número de identificación: ");
        String id = scanner.nextLine();
        System.out.print("Carrera: ");
        String carrera = scanner.nextLine();

        if (nombre.isEmpty() || apellido.isEmpty() || id.isEmpty() || carrera.isEmpty()) {
            System.out.println("Error: Todos los campos son obligatorios.");
            return;
        }

        Estudiante nuevoEstudiante = new Estudiante(nombre, apellido, edad, id, carrera);
        listaEstudiantes.add(nuevoEstudiante);
        System.out.println("Estudiante agregado con éxito.");
    }

    private static void eliminarEstudiante() {
        System.out.println("\n--- Eliminar Estudiante ---");
        System.out.print("Ingresa el número de identificación del estudiante a eliminar: ");
        String id = scanner.nextLine();

        Estudiante estudianteAEliminar = null;
        for (Estudiante est : listaEstudiantes) {
            if (est.getNumeroIdentificacion().equals(id)) {
                estudianteAEliminar = est;
                break;
            }
        }

        if (estudianteAEliminar != null) {
            listaEstudiantes.remove(estudianteAEliminar);
            System.out.println("Estudiante eliminado con éxito.");
        } else {
            System.out.println("Error: No se encontró ningún estudiante con esa identificación.");
        }
    }

    private static void buscarEstudiante() {
        System.out.println("\n--- Buscar Estudiante ---");
        System.out.print("Ingresa el nombre o el número de identificación del estudiante: ");
        String busqueda = scanner.nextLine();
        boolean encontrado = false;

        for (Estudiante est : listaEstudiantes) {
            if (est.getNombre().equalsIgnoreCase(busqueda) || est.getNumeroIdentificacion().equals(busqueda)) {
                System.out.println(est.toString());
                encontrado = true;
                break;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron estudiantes que coincidan con la búsqueda.");
        }
    }

    private static void listarEstudiantesPorCarrera() {
        System.out.println("\n--- Listar Estudiantes por Carrera ---");
        System.out.print("Ingresa el nombre de la carrera: ");
        String carrera = scanner.nextLine();
        boolean encontrado = false;

        for (Estudiante est : listaEstudiantes) {
            if (est.getCarrera().equalsIgnoreCase(carrera)) {
                System.out.println(est.toString());
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontraron estudiantes en esa carrera.");
        }
    }

    private static void calcularPromedioEdad() {
        System.out.println("\n--- Calcular Promedio de Edad ---");
        if (listaEstudiantes.isEmpty()) {
            System.out.println("No hay estudiantes para calcular el promedio.");
            return;
        }

        int sumaEdades = 0;
        for (Estudiante est : listaEstudiantes) {
            sumaEdades += est.getEdad();
        }

        double promedio = (double) sumaEdades / listaEstudiantes.size();
        System.out.printf("El promedio de edad de todos los estudiantes es: %.2f años\n", promedio);
    }

    private static void actualizarInformacion() {
        System.out.println("\n--- Actualizar Información de Estudiante ---");
        System.out.print("Ingresa el número de identificación del estudiante a actualizar: ");
        String id = scanner.nextLine();

        Estudiante estudianteAActualizar = null;
        for (Estudiante est : listaEstudiantes) {
            if (est.getNumeroIdentificacion().equals(id)) {
                estudianteAActualizar = est;
                break;
            }
        }

        if (estudianteAActualizar != null) {
            System.out.println("Información actual: " + estudianteAActualizar.toString());
            System.out.println("¿Qué deseas actualizar?");
            System.out.println("1. Carrera");
            System.out.println("2. Edad");
            System.out.print("Elige una opción: ");
            try {
                int opcionActualizar = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                switch (opcionActualizar) {
                    case 1:
                        System.out.print("Nueva carrera: ");
                        String nuevaCarrera = scanner.nextLine();
                        estudianteAActualizar.setCarrera(nuevaCarrera);
                        System.out.println("Carrera actualizada con éxito.");
                        break;
                    case 2:
                        int nuevaEdad = -1;
                        while (nuevaEdad <= 0) {
                            System.out.print("Nueva edad: ");
                            nuevaEdad = scanner.nextInt();
                            scanner.nextLine();
                            if (nuevaEdad <= 0) {
                                System.out.println("La edad debe ser un número positivo.");
                            }
                        }
                        estudianteAActualizar.setEdad(nuevaEdad);
                        System.out.println("Edad actualizada con éxito.");
                        break;
                    default:
                        System.out.println("Opción no válida.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Por favor, ingresa un número.");
                scanner.nextLine(); // Limpiar el buffer
            }
        } else {
            System.out.println("Error: No se encontró ningún estudiante con esa identificación.");
        }
    }
}    
