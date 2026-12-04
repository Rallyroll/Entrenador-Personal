import java.io.IOException;
import java.util.Locale;
import java.io.FileWriter;
import java.nio.charset.StandardCharsets;
import java.io.BufferedReader;
import java.io.FileReader;

public class CatalogoDeRutinas {

    // Atributos
    private Rutina[] rutinas;
    private int numRutinas;

    public CatalogoDeRutinas(int maxRutinas) {
        // Inicialización del catálogo de rutinas
        rutinas = new Rutina[maxRutinas];
        numRutinas = 0;
    }

    public boolean agregarRutina(Rutina rutina) {
        // Añade una rutina al catálogo (si está completo, muestra un mensaje de error)
        boolean agregado = false;
        if (rutina != null){
            if (numRutinas < rutinas.length){
                rutinas[numRutinas] = rutina;
                numRutinas++;
                agregado = true;
            }
            else {
                System.out.println("No se pueden añadir más rutinas.");
            }
        }


        return agregado; // @todo MODIFICAR PARA DEVOLVER SI SE HA AÑADIDO LA RUTINA
    }

    public Rutina[] buscarRutinaPorNombre(String texto) {
        // Busca rutinas cuyo nombre contenga el texto (sin distinguir mayúsculas) y devuelve todas las encontradas
        int n = 0;
        for(int i = 0; i < numRutinas; i++){
            if (rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())) n++;
        }
        Rutina[] resultado = new Rutina[n];
        int j = 0;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i].getNombre().toLowerCase().contains(texto.toLowerCase())){
                resultado[j] = rutinas[i];
                j++;
            }
        }

        return resultado; // @todo MODIFICAR PARA DEVOLVER LAS RUTINAS ENCONTRADAS
    }

    public void guardarRutinasEnArchivo(String nombreArchivo) throws IOException {
        // Guarda las rutinas en un archivo de texto
        try (FileWriter escritor = new FileWriter(nombreArchivo, StandardCharsets.UTF_8)) {
            for (int i = 0; i < numRutinas; i++) {
                escritor.write(rutinas[i].toRawString());
            }

        }
    }

    public void cargarRutinasDeArchivo(String nombreArchivo, int maxEjercicios, int maxEstiramientos) throws IOException {
        // Carga las rutinas desde un archivo de texto y las añade al catálogo

        try (BufferedReader lector = new BufferedReader(new FileReader(nombreArchivo, StandardCharsets.UTF_8))) {
            Rutina rutina = null;
            String nombre = null;
            boolean enEstiramientos = false;
            String linea = lector.readLine();
            while (linea != null && !catalogoCompleto()){
                if (linea.isBlank());
                else if (rutina == null) {
                    nombre = linea;
                    rutina = new Rutina(nombre, 5, 5);   //TODO Revisar maxEj y maxEs
                    enEstiramientos = false;
                } else if (linea.equals("ESTIRAMIENTOS")) {
                    enEstiramientos = true;
                } else if (linea.equals("=====")) {
                    agregarRutina(rutina);
                    rutina = null;
                } else if (enEstiramientos) {
                    rutina.agregarEstiramiento(linea);
                } else {
                    rutina.agregarEjercicio(linea);
                }
                linea = lector.readLine();
            }
        }
        
        
    }

    public boolean catalogoCompleto() {
        // Comprueba si el catálogo de rutinas está completo
        return numRutinas==rutinas.length; // @todo MODIFICAR PARA DEVOLVER SI ESTÁ COMPLETO
    }

    public int numRutinas() {
        // Devuelve el número de rutinas en el catálogo
        return numRutinas; // @todo MODIFICAR PARA DEVOLVER EL NÚMERO DE RUTINAS
    }

    public void eliminarRutina(Rutina seleccionada) {
        int pos = -1;
        for (int i = 0; i < numRutinas; i++) {
            if (rutinas[i] == seleccionada){
                pos = i;
            }
        }
        if (pos != -1){
            for (int i = pos+1; i < numRutinas; i++) {
                rutinas[i-1] = rutinas[i];
            }
            numRutinas--;
            rutinas[numRutinas] = null;
        }
        // Elimina una rutina del catálogo
    }
}
