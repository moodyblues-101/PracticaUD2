import java.util.Scanner;

/**
 * Gestiona la caja de un parking: calcula el importe de cada estancia,
 * aplica el descuento correspondiente y muestra el resumen de caja.
 *
 * @author joel
 */
public class CajaParking {

    // Precios expresados en céntimos por minuto.
    private static final int PRECIO_COCHE = 4;
    private static final int PRECIO_MOTO = 2;
    private static final int PRECIO_FURGONETA = 6;

    // Se interpreta TARIFA_MAXIMA = 2 como un máximo de 2 euros por estancia.
    private static final int TARIFA_MAXIMA_CENTIMOS = 200;
    private static final int DESCUENTO_RESIDENTE = 20;
    private static final int MINUTOS_DIA = 24 * 60;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int vehiculosAtendidos = 0;
        int recaudacionTotal = 0;
        int minutosTotales = 0;
        boolean salirCaja = false;

        while (!salirCaja) {
            System.out.println("\n========== CAJA PARKING ==========");
            System.out.print("Tipo vehiculo (C/M/F) o FIN para cerrar la caja: ");
            String tipoTexto = sc.nextLine().trim().toUpperCase();

            if (tipoTexto.equals("FIN")) {
                salirCaja = true;
                continue;
            }

            if (tipoTexto.length() != 1) {
                System.out.println("Tipo de vehículo no válido.");
                continue;
            }

            char tipoVehiculo = tipoTexto.charAt(0);
            int precioPorMinuto;
            String nombreVehiculo;

            switch (tipoVehiculo) {
                case 'C':
                    precioPorMinuto = PRECIO_COCHE;
                    nombreVehiculo = "Coche";
                    break;
                case 'M':
                    precioPorMinuto = PRECIO_MOTO;
                    nombreVehiculo = "Moto";
                    break;
                case 'F':
                    precioPorMinuto = PRECIO_FURGONETA;
                    nombreVehiculo = "Furgoneta";
                    break;
                default:
                    System.out.println("Tipo de vehículo no válido. Usa C, M o F.");
                    continue;
            }

            // Validar hora de entrada con formato HH:MM.
            String horaEntradaTexto;
            int horaEntrada = 0;
            int minutoEntrada = 0;
            boolean horaEntradaValida = false;

            do {
                System.out.print("Hora de entrada (HH:MM): ");
                horaEntradaTexto = sc.nextLine().trim();

                if (horaEntradaTexto.length() == 5 && horaEntradaTexto.charAt(2) == ':') {
                    boolean digitosValidos = true;

                    for (int i = 0; i < horaEntradaTexto.length(); i++) {
                        if (i != 2) {
                            char c = horaEntradaTexto.charAt(i);
                            if (c < '0' || c > '9') {
                                digitosValidos = false;
                                break;
                            }
                        }
                    }

                    if (digitosValidos) {
                        horaEntrada = Integer.parseInt(horaEntradaTexto.substring(0, 2));
                        minutoEntrada = Integer.parseInt(horaEntradaTexto.substring(3, 5));

                        if (horaEntrada >= 0 && horaEntrada <= 23 &&
                                minutoEntrada >= 0 && minutoEntrada <= 59) {
                            horaEntradaValida = true;
                        }
                    }
                }

                if (!horaEntradaValida) {
                    System.out.println("Hora no válida. Introduce una hora entre 00:00 y 23:59.");
                }
            } while (!horaEntradaValida);

            // Validar hora de salida con el mismo formato.
            String horaSalidaTexto;
            int horaSalida = 0;
            int minutoSalida = 0;
            boolean horaSalidaValida = false;

            do {
                System.out.print("Hora de salida (HH:MM): ");
                horaSalidaTexto = sc.nextLine().trim();

                if (horaSalidaTexto.length() == 5 && horaSalidaTexto.charAt(2) == ':') {
                    boolean digitosValidos = true;

                    for (int i = 0; i < horaSalidaTexto.length(); i++) {
                        if (i != 2) {
                            char c = horaSalidaTexto.charAt(i);
                            if (c < '0' || c > '9') {
                                digitosValidos = false;
                                break;
                            }
                        }
                    }

                    if (digitosValidos) {
                        horaSalida = Integer.parseInt(horaSalidaTexto.substring(0, 2));
                        minutoSalida = Integer.parseInt(horaSalidaTexto.substring(3, 5));

                        if (horaSalida >= 0 && horaSalida <= 23 &&
                                minutoSalida >= 0 && minutoSalida <= 59) {
                            horaSalidaValida = true;
                        }
                    }
                }

                if (!horaSalidaValida) {
                    System.out.println("Hora no válida. Introduce una hora entre 00:00 y 23:59.");
                }
            } while (!horaSalidaValida);

            // Convertir las horas a minutos para calcular correctamente la duración.
            int entradaEnMinutos = horaEntrada * 60 + minutoEntrada;
            int salidaEnMinutos = horaSalida * 60 + minutoSalida;

            // Si la salida es anterior a la entrada, la estancia cruza la medianoche.
            if (salidaEnMinutos < entradaEnMinutos) {
                salidaEnMinutos += MINUTOS_DIA;
            }

            int duracionMinutos = salidaEnMinutos - entradaEnMinutos;
            int duracionHoras = duracionMinutos / 60;
            int duracionMinutosRestantes = duracionMinutos % 60;

            // Validar si el cliente tiene derecho al descuento de residente.
            String respuestaResidente;
            boolean respuestaValida = false;
            boolean esResidente = false;

            do {
                System.out.print("¿Es residente? (S/N): ");
                respuestaResidente = sc.nextLine().trim().toUpperCase();

                if (respuestaResidente.equals("S")) {
                    esResidente = true;
                    respuestaValida = true;
                } else if (respuestaResidente.equals("N")) {
                    esResidente = false;
                    respuestaValida = true;
                } else {
                    System.out.println("Respuesta no válida. Introduce S o N.");
                }
            } while (!respuestaValida);

            // Calcular la tarifa en céntimos y aplicar el máximo por estancia.
            int costeSinLimite = precioPorMinuto * duracionMinutos;
            int costeAplicandoLimite = costeSinLimite;

            if (costeAplicandoLimite > TARIFA_MAXIMA_CENTIMOS) {
                costeAplicandoLimite = TARIFA_MAXIMA_CENTIMOS;
            }

            // El descuento se aplica después del límite máximo.
            int descuentoCentimos = 0;
            int costeFinal = costeAplicandoLimite;

            if (esResidente) {
                descuentoCentimos = (int) Math.round(
                        costeAplicandoLimite * DESCUENTO_RESIDENTE / 100.0
                );
                costeFinal -= descuentoCentimos;
            }

            // Actualizar los acumuladores solo después de completar una operación válida.
            vehiculosAtendidos++;
            recaudacionTotal += costeFinal;
            minutosTotales += duracionMinutos;

            System.out.println("\n========== RESUMEN DE ESTANCIA ==========");
            System.out.println("Vehículo: " + nombreVehiculo);
            System.out.printf("Entrada: %02d:%02d%n", horaEntrada, minutoEntrada);
            System.out.printf("Salida:  %02d:%02d%n", horaSalida, minutoSalida);
            System.out.printf("Tiempo estacionado: %d h %02d min%n",
                    duracionHoras, duracionMinutosRestantes);
            System.out.printf("Tarifa: %d céntimos/minuto%n", precioPorMinuto);
            System.out.printf("Importe antes del descuento: %d,%02d €%n",
                    costeAplicandoLimite / 100, costeAplicandoLimite % 100);

            if (costeSinLimite > TARIFA_MAXIMA_CENTIMOS) {
                System.out.println("Se ha aplicado la tarifa máxima de 2,00 €.");
            }

            if (esResidente) {
                System.out.printf("Descuento residente (%d %%): -%d,%02d €%n",
                        DESCUENTO_RESIDENTE, descuentoCentimos / 100, descuentoCentimos % 100);
            } else {
                System.out.println("Descuento residente: no aplicado.");
            }

            System.out.printf("TOTAL A PAGAR: %d,%02d €%n",
                    costeFinal / 100, costeFinal % 100);
        }

        int totalHoras = minutosTotales / 60;
        int totalMinutosRestantes = minutosTotales % 60;

        System.out.println("\n========== CIERRE DE CAJA ==========");
        System.out.println("Vehículos atendidos: " + vehiculosAtendidos);
        System.out.printf("Tiempo total de estacionamiento: %d h %02d min%n",
                totalHoras, totalMinutosRestantes);
        System.out.printf("Recaudación total: %d,%02d €%n",
                recaudacionTotal / 100, recaudacionTotal % 100);
        System.out.println("Caja cerrada.");

        sc.close();
    }
}
