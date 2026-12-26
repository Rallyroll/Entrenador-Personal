import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class PlanificadorSemanal {

    //Atributos
    private Rutina[] dias = new Rutina[7];

    public PlanificadorSemanal() {
        // Inicialización del planificador semanal
    }

    public void agregarEntrenamiento(int dia, Rutina rutina) {
        if (dia >= 0 && dia < dias.length){
            dias[dia] = rutina;
        }
        // Planifica una rutina en un día de la semana (0 = lunes ... 6 = domingo)
    }

    private boolean planVacio(){
        int n = 0;
        boolean vacio = false;
        for (int i = 0; i < dias.length; i++) {
            if (dias[i]==null) n++;
        }
        if (n == dias.length) vacio = true;

        return vacio;
    }

    @Override
    public String toString() {
        // Devuelve una representación en forma de tabla del planificador semanal
        int mayor = 0, ancho = "Miercoles".length()+1;
        if (!planVacio()){
            for (int i = 0; i < dias.length; i++) {
                if (dias[i] != null){
                    mayor = Math.max(mayor, dias[i].getNombre().length());
                }
            }
            ancho = Math.max(ancho, mayor+1);
        }
        StringBuilder sb = new StringBuilder();
        String separador = "-".repeat(dias.length*(ancho+1));
        sb.append(separador).append("\n");
        for (int i = 0; i < dias.length; i++) {
            sb.append(" ").append(Utilidades.posicionADiaSemana(i)).append(" ".repeat(ancho - Utilidades.posicionADiaSemana(i).length()));
        }
        sb.append("\n");
        sb.append(separador).append("\n");

        for (int i = 0; i < dias.length; i++) {
            if (dias[i] != null){
                sb.append(" ").append(dias[i].getNombre()).append(" ".repeat(ancho - dias[i].getNombre().length()));
            }
            else {
                sb.append(" ".repeat(ancho+1));
            }
        }
        sb.append("\n");

        sb.append(separador).append("\n");
        sb.append("\n");

        return sb.toString(); // @todo MODIFICAR PARA DEVOLVER LA CADENA CORRECTA
    }

    public void guardarPlanEnArchivo(String nombreArchivo) throws IOException {
        // Guarda el planificador semanal en un archivo de texto
        try (FileWriter escritor = new FileWriter(nombreArchivo, StandardCharsets.UTF_8)) {
            for (int i = 0; i < dias.length; i++) {
                escritor.write(Utilidades.posicionADiaSemana(i)+": ");
                if (dias[i] == null){
                    escritor.write("Descanso");
                    escritor.write("\n");
                } else {
                    escritor.write(dias[i].getNombre());
                    escritor.write("\n");
                }
            }
        }
    }
    public int diasDeEntrenamiento(){
        int n = 0;
        for (int i = 0; i < dias.length; i++){
            if(dias[i] != null) n++;
        }
        return n;
    }
    public boolean intercambiarDias(int dia1, int dia2){
        boolean intercambiado = false;
        if (dia1 >= 0 && dia1 < dias.length && dia2 >= 0 && dia2 < dias.length){
            Rutina resguardo = dias[dia1];
            dias[dia1] = dias[dia2];
            dias[dia2] = resguardo;
            intercambiado = true;
        }
        return intercambiado;
    }
    public int diaMasCargado(){
        int max = -1, diaCargado = -1;
        for(int i = 0; i < dias.length; i++){
            if(dias[i] != null){
                if(dias[i].getEjercicios().length > max){
                    diaCargado = i;
                    max = dias[i].getEjercicios().length;
                }
            }
        }
        return diaCargado;
    }
}
