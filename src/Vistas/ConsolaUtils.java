package Vistas;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public final class ConsolaUtils {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ISO_LOCAL_DATE;
    private static final DateTimeFormatter FORMATO_FECHA_HORA =
            DateTimeFormatter.ofPattern("uuuu-MM-dd HH:mm");

    private ConsolaUtils() {
    }

    public static String leerTexto(String mensaje) {
        return leerTexto(mensaje, false);
    }

    public static String leerTexto(String mensaje, boolean permitirVacio) {
        while (true) {
            System.out.print(mensaje);
            String texto = leerLinea().trim();
            if (permitirVacio || !texto.isEmpty()) {
                return texto;
            }
            System.out.println("La entrada no puede estar vacía.");
        }
    }

    public static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = leerLinea().trim();
            try {
                return Integer.parseInt(texto);
            } catch (Exception e) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    public static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = leerLinea().trim();
            try {
                double valor = Double.parseDouble(texto);
                if (Double.isFinite(valor)) {
                    return valor;
                }
            } catch (Exception e) {
            }
            System.out.println("Ingrese un número decimal válido.");
        }
    }

    public static boolean leerBoolean(String mensaje) {
        while (true) {
            String respuesta = leerTexto(mensaje).toUpperCase(Locale.ROOT);
            if (respuesta.equals("S") || respuesta.equals("SI") || respuesta.equals("SÍ")) {
                return true;
            }
            if (respuesta.equals("N") || respuesta.equals("NO")) {
                return false;
            }
            System.out.println("Responda S o N.");
        }
    }

    public static LocalDate leerFecha(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return LocalDate.parse(texto, FORMATO_FECHA);
            } catch (Exception e) {
                System.out.println("Formato inválido. Use AAAA-MM-DD (por ejemplo, 2026-12-31).");
            }
        }
    }

    public static LocalDateTime leerFechaHora(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            try {
                return LocalDateTime.parse(texto, FORMATO_FECHA_HORA);
            } catch (Exception e) {
                System.out.println("Formato inválido. Use AAAA-MM-DD HH:mm (por ejemplo, 2026-12-31 14:30).");
            }
        }
    }

    public static void pausar() {
        System.out.print("Presione Enter para continuar...");
        leerLinea();
    }

    private static String leerLinea() {
        if (!SCANNER.hasNextLine()) {
            throw new IllegalStateException("No hay más entradas disponibles en la consola.");
        }
        return SCANNER.nextLine();
    }
}
