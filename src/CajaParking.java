
import java.util.InputMismatchException;
import java.util.Scanner;

public class CajaParking {

    // Constantes de precio p/ minuto
    private static final int PRECIO_COCHE = 4;
    private static final int PRECIO_MOTO = 2;
    private static final int PRECIO_FURGONETA = 6;

    // Tarifa maxima por estancia
    private static final int TARIFA_MAXIMA = 2;

    // Descuento
    private static final int DESCUENTO_RESIDENTE = 20; // porcentaje

    // Menu
    private static final String OPCION_SALIR = "fin";

    // Scanner
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        String tipoVehiculo = "";
        char vehiculo;
        boolean salirMenu = false;
        do {
            System.out.print("Tipo vehiculo (C/M/F) o FIN para cerrar la caja: ");
            tipoVehiculo = sc.nextLine().trim().toLowerCase();
            if (tipoVehiculo.equals("c") || tipoVehiculo.equals("m") || tipoVehiculo.equals("f")) {
                vehiculo = tipoVehiculo.charAt(0);
                System.out.print
                        ("Ha elegido el vehiculo: " + vehiculo);

            } else if (tipoVehiculo.equals("fin")) {
                // TODO Resumen: Duración estancia y total a pagar
                System.out.println("===== Cierre de caja: =====");
                System.out.println("Vehículos atendidos: ");
                System.out.println("Recaudación: ");
                salirMenu = true;
            } else {
                System.out.println("Tipo no válido.");
            }
            sc.nextLine();

            // Hora entrada (HH:MM)
            String horaEntrada;
            boolean horaEntradaValida = false;
            int horaEntradaParsed = 0;
            int minutoEntradaParsed = 0;
            do {
                System.out.print("Hora de entrada (HH:MM): ");
                horaEntrada = sc.nextLine();
                boolean horaValida = false;
                boolean minutosValidos = false;
                int hora;
                int minutos;
                boolean hora1 = Character.isDigit(horaEntrada.charAt(0));
                boolean hora2 = Character.isDigit(horaEntrada.charAt(1));
                boolean minuto1 = Character.isDigit(horaEntrada.charAt(3));
                boolean minuto2 = Character.isDigit(horaEntrada.charAt(4));
                if (horaEntrada.length() == 5
                        && (hora1 && hora2)
                        && (minuto1 && minuto2)
                        && (horaEntrada.charAt(2) == ':')) {
                    try {
                        horaEntradaParsed = Integer.parseInt(horaEntrada.substring(0, 2));
                        if (horaEntradaParsed >= 0 && horaEntradaParsed <= 24) {
                            horaValida = true;
                            System.out.println("Hora valida");
                            System.out.println("horas: " + horaEntradaParsed);
                        } else {
                            System.out.println("Hora no válida");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("No ha introducido una hora válida");
                    }
                    try {
                        minutoEntradaParsed = Integer.parseInt(horaEntrada.substring(3, 5));
                        if (minutoEntradaParsed >= 0 && minutoEntradaParsed < 60) {
                            minutosValidos = true;
                            System.out.println("Minutos validos");
                            System.out.println("minutos: " + minutoEntradaParsed);
                        } else {
                            System.out.println("Minutos no válidos");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("No ha introducido una hora válida");
                    }
                    if (horaValida && minutosValidos)
                        horaEntradaValida = true;
                } else {
                    System.out.println("El formato no es válido");
                }
            } while (!horaEntradaValida);
            sc.nextLine();

            // Hora salida (HH:MM)
            String horaSalida;
            boolean horaSalidaValida = false;
            int horaSalidaParsed = 0;
            int minutoSalidaParsed = 0;

            do {
                System.out.print("Hora de salida (HH:MM): ");
                horaSalida = sc.nextLine();
                boolean horaValida = false;
                boolean minutosValidos = false;
                int hora;
                int minutos;
                boolean hora1 = Character.isDigit(horaSalida.charAt(0));
                boolean hora2 = Character.isDigit(horaSalida.charAt(1));
                boolean minuto1 = Character.isDigit(horaSalida.charAt(3));
                boolean minuto2 = Character.isDigit(horaSalida.charAt(4));
                if (horaSalida.length() == 5
                        && (hora1 && hora2)
                        && (minuto1 && minuto2)
                        && (horaSalida.charAt(2) == ':')) {
                    try {
                        horaSalidaParsed = Integer.parseInt(horaSalida.substring(0, 2));
                        if (horaSalidaParsed >= 0 && horaSalidaParsed <= 24) {
                            horaValida = true;
                            System.out.println("Hora valida");
                            System.out.println("horas: " + horaSalidaParsed);
                        } else {
                            System.out.println("Hora no válida");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("No ha introducido una hora válida");
                    }
                    try {
                        minutoSalidaParsed = Integer.parseInt(horaSalida.substring(3, 5));
                        if (minutoSalidaParsed >= 0 && minutoSalidaParsed < 60) {
                            minutosValidos = true;
                            System.out.println("Minutos validos");
                            System.out.println("minutos: " + minutoSalidaParsed);
                        } else {
                            System.out.println("Minutos no válidos");
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("No ha introducido una hora válida");
                    }
                    if (horaValida && minutosValidos)
                        horaSalidaValida = true;
                } else {
                    System.out.println("El formato no es válido");
                }
            } while (!horaSalidaValida);
            sc.nextLine();

            // Calcular duración estancia
            int duracionH = 0, duracionM = 0;
            String duracionEstancia;
            if (horaSalidaParsed > horaEntradaParsed) {
                duracionH = horaSalidaParsed - horaEntradaParsed;
                duracionM = minutoSalidaParsed - minutoEntradaParsed;
                duracionEstancia = String.format("%dh%dm", duracionH, duracionM);
                System.out.println(duracionEstancia);
            }
            //duracionEstancia = Integer.toString(duracionH,duracionM);
        } while (!salirMenu);
        sc.close(); // cerramos Scanner


        // Tipo vehiculo (C/M/F) o FIN


        // Hora entrada (HH:MM) y hora salida

        // ¿Es residente? (S/N)

        // Resumen: Duracion estacia y total a pagar
    }
}
