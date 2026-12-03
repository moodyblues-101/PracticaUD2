import java.util.Scanner;

/**
 * Valida el formato de un DNI español y comprueba su letra de control.
 *
 * @author joel
 */
public class ValidarDNI {

    private static final int LONGITUD_DNI = 9;
    private static final int MODULO_DNI = 23;
    private static final String LETRAS_DNI = "TRWAGMYFPDXBNJZSQVHLCKE";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce el DNI (8 números y una letra): ");
        String dni = sc.nextLine().trim().toUpperCase();

        boolean formatoValido = dni.length() == LONGITUD_DNI;

        // Comprobar que los ocho primeros caracteres sean dígitos.
        if (formatoValido) {
            for (int i = 0; i < 8; i++) {
                char caracter = dni.charAt(i);

                if (caracter < '0' || caracter > '9') {
                    formatoValido = false;
                    break;
                }
            }
        }

        // Comprobar que el último carácter sea una letra del alfabeto de control.
        if (formatoValido) {
            char letraIntroducida = dni.charAt(8);
            boolean esLetraMayuscula = letraIntroducida >= 'A' && letraIntroducida <= 'Z';

            if (!esLetraMayuscula) {
                formatoValido = false;
            }
        }

        if (!formatoValido) {
            System.out.println("DNI no válido: el formato debe ser 8 dígitos seguidos de una letra.");
        } else {
            int numeroDNI = Integer.parseInt(dni.substring(0, 8));
            char letraIntroducida = dni.charAt(8);
            int posicionLetra = numeroDNI % MODULO_DNI;
            char letraCalculada = LETRAS_DNI.charAt(posicionLetra);

            System.out.println("Número: " + numeroDNI);
            System.out.println("Letra calculada: " + letraCalculada);
            System.out.println("Letra introducida: " + letraIntroducida);

            if (letraCalculada == letraIntroducida) {
                System.out.println("DNI válido.");
            } else {
                System.out.println("DNI no válido: la letra de control no coincide.");
            }
        }

        sc.close();
    }
}
