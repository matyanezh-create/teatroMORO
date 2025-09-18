import java.util.Scanner;

public class TeatroMoro {
    
    static final int TOTAL_ASIENTOS = 20;
    static boolean[] asientos = new boolean[TOTAL_ASIENTOS]; // true si está vendido o reservado
    static String[] estados = new String[TOTAL_ASIENTOS]; // "disponible", "reservado", "vendido"
    
    static int reservados = 0;
    static int vendidos = 0;
    static final double PRECIO = 5000.0;
    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        inicializarAsientos();
        mostrarMenu();
    }

    public static void inicializarAsientos() {
        for (int i = 0; i < TOTAL_ASIENTOS; i++) {
            asientos[i] = false;
            estados[i] = "disponible";
        }
    }

    public static void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n==== MENÚ TEATRO MORO ====");
            System.out.println("1. Reservar un asiento");
            System.out.println("2. Modificar una reserva");
            System.out.println("3. Comprar entradas");
            System.out.println("4. Imprimir boleta");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1 -> reservarAsiento();
                case 2 -> modificarReserva();
                case 3 -> comprarEntrada();
                case 4 -> imprimirBoleta();
                case 5 -> System.out.println("Gracias por usar el sistema.");
                default -> System.out.println("Opción no válida.");
            }

        } while (opcion != 5);
    }

    public static void reservarAsiento() {
        System.out.print("Ingrese el número de asiento a reservar (1-20): ");
        int asiento = scanner.nextInt() - 1;

        if (asientoValido(asiento)) {
            if (estados[asiento].equals("disponible")) {
                estados[asiento] = "reservado";
                reservados++;
                System.out.println("Asiento " + (asiento + 1) + " reservado con éxito.");
            } else {
                System.out.println("El asiento ya está " + estados[asiento] + ".");
            }
        } else {
            System.out.println("Número de asiento inválido.");
        }
    }

    public static void modificarReserva() {
        System.out.print("Ingrese el número de asiento reservado que desea cambiar (1-20): ");
        int asientoActual = scanner.nextInt() - 1;

        if (asientoValido(asientoActual) && estados[asientoActual].equals("reservado")) {
            System.out.print("Ingrese el nuevo número de asiento (1-20): ");
            int nuevoAsiento = scanner.nextInt() - 1;

            if (asientoValido(nuevoAsiento) && estados[nuevoAsiento].equals("disponible")) {
                estados[asientoActual] = "disponible";
                estados[nuevoAsiento] = "reservado";
                System.out.println("Reserva modificada al asiento " + (nuevoAsiento + 1));
            } else {
                System.out.println("El nuevo asiento no está disponible.");
            }
        } else {
            System.out.println("No existe una reserva en ese asiento.");
        }
    }

    public static void comprarEntrada() {
        System.out.print("Ingrese el número de asiento a comprar (1-20): ");
        int asiento = scanner.nextInt() - 1;

        if (asientoValido(asiento)) {
            if (estados[asiento].equals("disponible") || estados[asiento].equals("reservado")) {
                if (estados[asiento].equals("reservado")) {
                    reservados--;
                }
                estados[asiento] = "vendido";
                vendidos++;
                System.out.println("Asiento " + (asiento + 1) + " comprado con éxito.");
            } else {
                System.out.println("El asiento ya está vendido.");
            }
        } else {
            System.out.println("Número de asiento inválido.");
        }
    }

    public static void imprimirBoleta() {
        System.out.println("\n====== BOLETA DE COMPRA ======");
        double total = 0;
        for (int i = 0; i < TOTAL_ASIENTOS; i++) {
            if (estados[i].equals("vendido")) {
                System.out.println("Asiento: " + (i + 1) + " - Precio: $" + PRECIO);
                total += PRECIO;
                // PUNTO DE DEPURACIÓN 1: Validar datos del asiento
            }
        }
        System.out.println("-------------------------------");
        System.out.println("Total a pagar: $" + total);
        System.out.println("Gracias por su compra.");
        // PUNTO DE DEPURACIÓN 2: Validar cálculo total
        // PUNTO DE DEPURACIÓN 3: Validar número de entradas vendidas
    }

    public static boolean asientoValido(int asiento) {
        return asiento >= 0 && asiento < TOTAL_ASIENTOS;
    }
}
