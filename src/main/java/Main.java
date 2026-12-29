public class Main {
    public static void main(String[] args) {
        // Comprueba los argumentos de la línea de comandos y lanza la interfaz de usuario
        try {
            boolean ok = (args.length == 3) || (args.length == 4);
            int a = 0, b = 0, c = 0;
            String d = null;
            if (ok){
                a = numeroNoNegativo(args[0]);
                b = numeroNoNegativo(args[1]);
                c = numeroNoNegativo(args[2]);
                if (args.length == 4) d = args[3];
                ok = a >= 0 && b >= 0 && c >= 0;
            }
            if (ok && args.length == 3) {
                new InterfazUsuario(a, b, c).iniciar();
            }
            else if (ok){
                new InterfazUsuario(a, b, c, d).iniciar();
            } else {
                System.out.println("Uso: java Main <maxEjerciciosPorRutina> <maxEstiramientosPorRutina> <maxRutinasEnCatalogo> [archivoRutinas]");
            }
        }catch (Exception e){
            System.out.println("Error inesperado: " + e.getMessage());
        }
    }

    private static int numeroNoNegativo (String texto){
        int n;
        try {
            n = Integer.parseInt(texto);
        } catch (NumberFormatException e){
            n = -1;
        }
        return n < 0 ? -1 : n;
    }
}
