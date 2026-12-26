import java.io.IOException;
import java.util.Scanner;

public class InterfazUsuario {
    private CatalogoDeRutinas catalogo;
    private PlanificadorSemanal planificador;
    private int maxEjercicios;
    private int maxEstiramientos;

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo) {
        // Inicialización de la herramienta de entrenamiento
        this.maxEjercicios = maxEjercicios;
        this.maxEstiramientos = maxEstiramientos;
        catalogo = new CatalogoDeRutinas(maxRutinasEnCatalogo);
        planificador = new PlanificadorSemanal();
    }

    public InterfazUsuario(int maxEjercicios, int maxEstiramientos, int maxRutinasEnCatalogo, String archivoRutinas) {
        this(maxEjercicios, maxEstiramientos, maxRutinasEnCatalogo);
        try {
            catalogo.cargarRutinasDeArchivo(archivoRutinas, maxEjercicios, maxEstiramientos);
        } catch (IOException e) {
            System.out.println("Mensaje1");
        }

        // Cargar las rutinas predefinidas al iniciar la aplicación
    }

    public void iniciar() {
        Scanner scanner = new Scanner(System.in);
        menuPrincipal(scanner);
        scanner.close();
    }

    private void menuPrincipal(Scanner scanner) {
        // Muestra el menú principal y gestiona la entrada del usuario para dirigirlo a la opción seleccionada
        int opcion = 0;
        while (opcion != 7){
            System.out.println("--- Menú Principal ---");
            System.out.println("1. Agregar Rutina");
            System.out.println("2. Consultar/Editar Rutina");
            System.out.println("3. Planificar Entrenamientos");
            System.out.println("4. Guardar Rutinas");
            System.out.println("5. Cargar Rutinas");
            System.out.println("6. Guardar Plan Semanal");
            System.out.println("7. Salir");
            System.out.println();
            opcion = Utilidades.leerNumero(scanner, "Elige una opción: ", 1, 7);
            switch (opcion){
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    guardarRutinas(scanner);
                    break;
                case 5:
                    break;
                case 6:
                    break;
                default:
                    break;
            }
        }
    }

    private void agregarRutina(Scanner scanner) {
        // Solicita al usuario los datos de la rutina y la añade al catálogo
        Rutina rutina;
        String nombre = Utilidades.leerCadena(scanner, "Nombre de la rutina: ");
        rutina = new Rutina(nombre, maxEjercicios, maxEstiramientos);
        Utilidades.leerCadena(scanner, "Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
        String linea = scanner.nextLine();
        while (!linea.equalsIgnoreCase("fin")){
            rutina.agregarEjercicio(linea);
            linea = scanner.nextLine();
        }
        Utilidades.leerCadena(scanner, "Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
        while (!linea.equalsIgnoreCase("fin")){
            rutina.agregarEstiramiento(linea);
            linea = scanner.nextLine();
        }
    }

    private void consultarRutina(Scanner scanner) {
        // Busca una rutina por su nombre y activa el menú de edición
    }

    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        // Solicita al usuario un texto para buscar y seleccionar una rutina por su nombre
        return null; // @todo MODIFICAR PARA DEVOLVER LA RUTINA SELECCIONADA (null si el usuario cancela)
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        // Pantalla de edición de rutina
    }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        // Muestra las rutinas encontradas y solicita al usuario que elija una
        return null; // @todo MODIFICAR PARA DEVOLVER LA RUTINA SELECCIONADA
    }

    private void planificarEntrenamientos(Scanner scanner) {
        // Inicia el proceso de planificación de entrenamientos
    }

    private void guardarRutinas(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y guarda las rutinas en ese archivo
        System.out.print("Introduce el nombre del archivo donde guardar las rutinas: ");
        String archivo = scanner.nextLine();
        try{
            catalogo.guardarRutinasEnArchivo(archivo);
        }catch (IOException e){
            System.out.println("Error al guardar el archivo");
        }
        System.out.println("Rutinas guardadas en " + archivo);
    }

    private void cargarRutinas(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y carga las rutinas desde ese archivo
        try {
            String archivo = scanner.nextLine();
            catalogo.cargarRutinasDeArchivo(archivo, maxEjercicios, maxEstiramientos);
        } catch (IOException e){
            System.out.println("Error al cargar el archivo");
        }
    }

    private void guardarPlanSemanal(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y guarda el plan semanal en ese archivo
    }
}
