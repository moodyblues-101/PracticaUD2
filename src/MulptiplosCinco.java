import java.util.Scanner;

public class MulptiplosCinco {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Introduce un número N: ");
        int n = entrada.nextInt();
        int suma = 0, cantidad = 0;
        for (int i = 1; i <= n; i++) {
            if (i % 5 == 0) {
                suma += i;
                cantidad++;
            }
        }
        double media = (double) suma / cantidad;
        System.out.println("Múltiplos de 5 entre 1 y " + n + ": " + cantidad);
        System.out.println("Suma: " + suma + " | Media: " + media);
        entrada.close();
    }
}