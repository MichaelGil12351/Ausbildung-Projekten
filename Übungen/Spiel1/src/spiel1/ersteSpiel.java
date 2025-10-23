package spiel1;

import java.util.Scanner;

public class ersteSpiel {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useDelimiter(";;");

        final int PUNTUACION_SUPERAR = 3;
        final int NUMERO_ERRORES = 6;
        String jugadores[] = new String[2];
        int puntos[] = new int[2];
        int turno = 0;

        String palabraElegida;
        String pista;

        char abecedario[] = generaCaracteres();
        boolean caracteresInsertados[] = new boolean[26];
        int numeroErrores = NUMERO_ERRORES;

        String palabraAdivinar;
        String palabraUsuario;

        int remplazos;

        for (int i = 0; i < jugadores.length; i++) {
            jugadores[i] = getString(sc, "Enter the player name: " + (i + 1));
        }

        while (fin(puntos, 3)) {

            palabraElegida = validar(sc, "Escriba una palabra con solo caracteres y sin espacios, Jugador: " + jugadores[turno], "Error, escribe palabra");

            pista = palabraElegida = getString(sc, "Enter a pista " + jugadores[turno].toLowerCase());

            espacios(30);
            palabraAdivinar = rellenaGuiones(palabraElegida);

            while (!palabraCorrecta(palabraAdivinar, palabraElegida) && numeroErrores > 0) {

                System.out.println("Pista" + pista);
                mostrarPalabra(palabraAdivinar);
                mostrarRepetidos(abecedario, caracteresInsertados);

                palabraUsuario = getString(sc, "Escribe una letra, si escribes una palabra sera como escribir la solucion");

                if (palabraUsuario.length() == 1) {

                    if (Character.isAlphabetic(palabraUsuario.charAt(0))) {

                        if (numRemplazos(palabraElegida, palabraUsuario.charAt(0)) > 0);
                        palabraAdivinar = remplazar(palabraElegida, palabraAdivinar, palabraUsuario.charAt(0));
                    } else {
                        numeroErrores--;
                        System.out.println("Error, te quedan " + numeroErrores + "errores");
                    }
                } else {

                }

            }
            if (numeroErrores > 0) {
                puntos[turno]++;
            } else {
                sumarPuntosOtroJugador(puntos, 1, turno);
            }

            numeroErrores = NUMERO_ERRORES;

        }

    }

    public static String getString(Scanner sc, String message) {
        System.out.println(message);
        return sc.next();
    }

    public static char[] generaCaracteres() {
        char[] caracteres = new char[26];
        for (int i = 0, j = 97; i < caracteres.length; i++, j++) {
            caracteres[i] = (char) j;
        }

        return caracteres;
    }

    public static boolean comprobarAlfabeticos(String cadena) {

        char caracter;

        for (int i = 0; i < cadena.length(); i++) {
            caracter = cadena.charAt(i);
            if (!Character.isAlphabetic(caracter)) {
                return true;
            }
        }

        return false;
    }

    public static boolean fin(int puntos[], int puntuacionSuperar) {

        for (int i = 0; i < 10; i++) {
            if (puntos[i] >= puntuacionSuperar) {
                return true;
            }
        }
        return false;
    }

    public static String validar(Scanner sc, String mensaje, String mensajeError) {
        String palabra;
        do {
            palabra = getString(sc, mensaje).toLowerCase();

            if (comprobarAlfabeticos(palabra) && palabra.length() <= 1) {
                System.out.println(mensajeError);
            }
        } while (comprobarAlfabeticos(palabra));

        return palabra;
    }

    public static void espacios(int numSaltos) {
        for (int i = 0; i < numSaltos; i++) {
            System.out.println("");

        }
    }

    public static String rellenaGuiones(String cadena) {

        String palabra = "";

        for (int i = 0; i < cadena.length(); i++) {
            palabra += "_";
        }

        return palabra;
    }

    public static void mostrarPalabra(String cadena) {

        String palabra = "";

        for (int i = 0; i < cadena.length(); i++) {
            System.out.println(cadena.charAt(i) + "");
        }
        System.out.println("");

    }

    public static boolean palabraCorrecta(String palabraOriginal, String palabraUsuario) {

        return palabraOriginal.equals(palabraUsuario);
    }

    public static void mostrarRepetidos(char[] abecedario, boolean insertados[]) {

        System.out.println("Repetidas: ");

        for (int i = 0; i < insertados.length; i++) {
            if (insertados[i]) {
                System.out.println(abecedario[i]);
            }
        }
    }

    public static void sumarPuntosOtroJugador(int[] puntos, int puntosSuperar, int pos_excluida) {

        for (int i = 0; i < puntos.length; i++) {

            if (i != pos_excluida) {
                puntos[i]++;
            }
        }
    }

    public static int numRemplazos(String cadenaOriginal, char caracter) {
        int remplazos = 0;
        char caracterCadena;
        for (int i = 0; i < cadenaOriginal.length(); i++) {
            caracterCadena = cadenaOriginal.charAt(i);

            if (caracterCadena == caracter) {
                remplazos++;
            }
        }

        return remplazos;
    }

    public static String remplazar(String cadenaOriginal, String cadenaRemplazar, char caracter) {

        String cadenaRemplazo = "";
        char caracterCadena;
        for (int i = 0; i < cadenaOriginal.length(); i++) {
            caracterCadena = cadenaOriginal.charAt(i);

            if (caracterCadena == caracter) {
                cadenaRemplazo += caracter;
            } else {
                cadenaRemplazo += cadenaRemplazar.charAt(i);
            }
        }

        return cadenaRemplazo;
    }
}
