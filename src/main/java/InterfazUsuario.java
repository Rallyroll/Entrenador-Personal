//Completado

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
            System.out.println("Error al cargar el archivo.");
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
                    // TODO: Terminar
                    agregarRutina(scanner);
                    break;
                case 2:
                    consultarRutina(scanner);
                    break;
                case 3:
                    planificarEntrenamientos(scanner);
                    break;
                case 4:
                    guardarRutinas(scanner);
                    break;
                case 5:
                    cargarRutinas(scanner);
                    break;
                case 6:
                    guardarPlanSemanal(scanner);
                    break;
                default:
                    break;
            }
        }
    }

    private void agregarRutina(Scanner scanner) {
        // Solicita al usuario los datos de la rutina y la añade al catálogo
        if (!catalogo.catalogoCompleto()) {
            Rutina rutina;
            String nombre = Utilidades.leerCadena(scanner, "Nombre de la rutina: ");
            if(existeRutinaIgual(nombre)){
                System.out.println("Ya existe una rutina con ese nombre.");
            } else {
                rutina = new Rutina(nombre, maxEjercicios, maxEstiramientos);
                System.out.println("Introduce los ejercicios (una línea por ejercicio, escribe 'fin' para terminar):");
                String linea = scanner.nextLine();
                while (!linea.equalsIgnoreCase("fin" ) && rutina.numEjercicios() < maxEjercicios) {
                    rutina.agregarEjercicio(linea);
                    linea = scanner.nextLine();
                }
                if (rutina.numEjercicios() >= maxEjercicios) System.out.println("No se pueden añadir más ejercicios.");
                System.out.println("Introduce los estiramientos (una línea por estiramiento, escribe 'fin' para terminar):");
                linea = scanner.nextLine();
                while (!linea.equalsIgnoreCase("fin") && rutina.numEstiramientos() < maxEstiramientos) {
                    rutina.agregarEstiramiento(linea);
                    linea = scanner.nextLine();
                }
                if (rutina.numEstiramientos() >= maxEstiramientos) {
                    System.out.println("No se pueden añadir más estiramientos.");
                }
                catalogo.agregarRutina(rutina);
                System.out.println("¡Rutina agregada exitosamente!");
            }
        }
        else {
            System.out.println("No se pudo añadir la rutina.");
        }
    }
    private boolean existeRutinaIgual(String nombre){
        boolean coincidencia = false;
        nombre = nombre.toLowerCase();
        Rutina[] iguales = catalogo.buscarRutinaPorNombre(nombre);
        if (iguales.length != 0){
            int i = 0;
            while (!coincidencia && i < iguales.length){
                if (iguales[i].getNombre().toLowerCase().equals(nombre)) coincidencia = true;
                i++;
            }
        }
        return coincidencia;
    }

    private void consultarRutina(Scanner scanner) {
        // Busca una rutina por su nombre y activa el menú de edición
        Rutina rutina = buscarRutinaPorNombre(scanner);
        if (rutina != null) editarRutina(scanner, rutina);
    }

    private Rutina buscarRutinaPorNombre(Scanner scanner) {
        // Solicita al usuario un texto para buscar y seleccionar una rutina por su nombre
        Rutina elegido = null;
        boolean terminar = false;
        while (!terminar){
            String buscado = Utilidades.leerCadena(scanner, "Introduce el texto de la rutina a buscar (-FIN- para volver): ");
            if (buscado.equalsIgnoreCase("-FIN-")){
                terminar = true;
            } else {
                Rutina[] encontrados = catalogo.buscarRutinaPorNombre(buscado);
                if (encontrados.length == 0){
                    System.out.println("No se encontraron rutinas.");
                } else {
                    elegido = seleccionarRutina(scanner, encontrados);
                    terminar = true;
                }
            }
        }
        return elegido; // @todo MODIFICAR PARA DEVOLVER LA RUTINA SELECCIONADA (null si el usuario cancela)
    }

    private void editarRutina(Scanner scanner, Rutina seleccionada) {
        // Pantalla de edición de rutina
        int opcion = 0;
        System.out.println(seleccionada);
        opcion = Utilidades.leerNumero(scanner, "1. Añadir ejercicio\n2. Añadir estiramiento\n3. Eliminar rutina\n4. Volver\n5. Duplicar rutina\n", 1, 5);
        switch (opcion) {
            case 1:
                seleccionada.agregarEjercicio(Utilidades.leerCadena(scanner, "Introduce el ejercicio a añadir: "));
                break;
            case 2:
                seleccionada.agregarEstiramiento(Utilidades.leerCadena(scanner, "Introduce el estiramiento a añadir: "));
                break;
            case 3:
                catalogo.eliminarRutina(seleccionada);
                System.out.println("Rutina eliminada.");
                break;
            case 5:
                duplicarRutina(scanner, seleccionada);
                break;
            default:
                break;
        }
    }
    private void duplicarRutina(Scanner scanner, Rutina original){
        String nombre = Utilidades.leerCadena(scanner, "Introduce el nombre de la copia: ");
        if(!existeRutinaIgual(nombre)){
            Rutina copia = new Rutina(nombre, original.getMaxEjercicios(), original.getMaxEstiramientos());
            String[] ejercicios = original.getEjercicios();
            for (int i = 0; i < ejercicios.length; i++){
                copia.agregarEjercicio(ejercicios[i]);
            }
            String[] estiramientos = original.getEstiramientos();
            for (int i = 0; i < estiramientos.length; i++){
                copia.agregarEstiramiento(estiramientos[i]);
            }

            if(!catalogo.agregarRutina(copia)){
                System.out.println("No se pudo duplicar la rutina.");
            } else {
                System.out.println("Rutina duplicada.");
            }

        } else {
            System.out.println("Ya existe una rutina con ese nombre.");
        }
    }

    private Rutina seleccionarRutina(Scanner scanner, Rutina[] rutinas) {
        // Muestra las rutinas encontradas y solicita al usuario que elija una

        System.out.println("Rutinas encontradas:");
        for (int i = 0; i < rutinas.length; i++) {
            System.out.println(i+1 + ". " + rutinas[i].getNombre());
        }
        int n = Utilidades.leerNumero(scanner, "Elige una rutina: ", 1, rutinas.length);
        return rutinas[n-1]; // @todo MODIFICAR PARA DEVOLVER LA RUTINA SELECCIONADA
    }

    private void planificarEntrenamientos(Scanner scanner) {
        // Inicia el proceso de planificación de entrenamientos
        System.out.println("Planificación de entrenamientos para la semana:");
        System.out.println(planificador);
        int dia = Utilidades.leerDiaDeLaSemana(scanner, "Introduce el día de la semana (L, M, X, J, V, S, D): ");
        Rutina rutina = buscarRutinaPorNombre(scanner);
        if (rutina != null){
            planificador.agregarEntrenamiento(dia, rutina);
            System.out.println("Rutina planificada para " + Utilidades.posicionADiaSemana(dia));
        }
    }

    private void guardarRutinas(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y guarda las rutinas en ese archivo
        String archivo = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar las rutinas: ");
        try{
            catalogo.guardarRutinasEnArchivo(archivo);
            System.out.println("Rutinas guardadas en " + archivo);
        }catch (IOException e){
            System.out.println("Error al guardar el archivo.");
        }

    }

    private void cargarRutinas(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y carga las rutinas desde ese archivo
        String archivo = Utilidades.leerCadena(scanner, "Introduce la ruta del archivo de donde cargar las rutinas: ");
        try {
            catalogo.cargarRutinasDeArchivo(archivo, maxEjercicios, maxEstiramientos);
            System.out.println("Rutinas cargadas desde " + archivo);
        } catch (IOException e){
            System.out.println("Error al cargar el archivo.");
        }
    }

    private void guardarPlanSemanal(Scanner scanner) {
        // Solicita al usuario un nombre de archivo y guarda el plan semanal en ese archivo
        String archivo = Utilidades.leerCadena(scanner, "Introduce el nombre del archivo donde guardar el plan semanal: ");
        try {
            planificador.guardarPlanEnArchivo(archivo);
            System.out.println("Plan semanal guardado en " + archivo);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo.");
        }

    }
}