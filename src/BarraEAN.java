import java.util.Scanner;

/**
 * Comprueba si un código de barras EAN-13 tiene un formato correcto
 * y si su dígito de control coincide con el calculado.
 *
 * @author joel
 */
public class BarraEAN {

    private static final int LONGITUD_EAN = 13;
    private static final int DIGITOS_CONTROL = 12;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce un código EAN-13: ");
        String codigo = sc.nextLine().trim();

        boolean formatoValido = codigo.length() == LONGITUD_EAN;

        // Primero se comprueba la longitud y después que todos los caracteres sean dígitos.
        if (formatoValido) {
            for (int i = 0; i < codigo.length(); i++) {
                char caracter = codigo.charAt(i);

                if (caracter < '0' || caracter > '9') {
                    formatoValido = false;
                    break;
                }
            }
        }

        if (!formatoValido) {
            System.out.println("Código no válido: debe contener exactamente 13 dígitos.");
        } else {
            int suma = 0;

            // EAN-13: desde la izquierda, posiciones impares pesan 1 y las pares pesan 3.
            for (int i = 0; i < DIGITOS_CONTROL; i++) {
                int digito = codigo.charAt(i) - '0';

                if (i % 2 == 0) {
                    suma += digito;
                } else {
                    suma += digito * 3;
                }
            }

            int resto = suma % 10;
            int digitoControlCalculado = (10 - resto) % 10;
            int digitoControlRecibido = codigo.charAt(12) - '0';

            System.out.println("Suma ponderada: " + suma);
            System.out.println("Dígito de control calculado: " + digitoControlCalculado);
            System.out.println("Dígito de control recibido: " + digitoControlRecibido);

            if (digitoControlCalculado == digitoControlRecibido) {
                System.out.println("Código EAN-13 válido.");
            } else {
                System.out.println("Código EAN-13 no válido: el dígito de control no coincide.");
            }
        }

        sc.close();
    }
}
