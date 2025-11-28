
package Reyes_Eleana_E2;
import java.util.Scanner;
public class consola {
  private static EmailAccount[] cuentas = new EmailAccount[50];
    private static EmailAccount accountActual = null;

    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
        int opcion;

        // Menú principal
        do {
            System.out.println("----- MENÚ PRINCIPAL -----");
            System.out.println("1. LOGIN");
            System.out.println("2. CREAR ACCOUNT");
            System.out.println("0. SALIR");

            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer de entrada

            switch (opcion) {
                case 1:
                    login();
                    break;
                case 2:
                    crearAccount();
                    break;
                case 0:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // Función para realizar el login
    private static void login() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la dirección de email: ");
        String direccionEmail = scanner.nextLine();
        System.out.print("Ingrese la contraseña: ");
        String password = scanner.nextLine();

        for (EmailAccount cuenta : cuentas) {
            if (cuenta != null && cuenta.getDireccionEmail().equals(direccionEmail) && cuenta.getPassword().equals(password)) {
                accountActual = cuenta;
                menuPrincipal();
                return;
            }
        }

        System.out.println("Credenciales incorrectas. Volviendo al Menú Principal.");
    }

    // Función para crear una nueva cuenta
    private static void crearAccount() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la dirección de email deseada: ");
        String direccionEmail = scanner.nextLine();

        // Verificar si la dirección de email es única
        for (EmailAccount cuenta : cuentas) {
            if (cuenta != null && cuenta.getDireccionEmail().equals(direccionEmail)) {
                System.out.println("Dirección de email ya existente. Volviendo al Menú Principal.");
                return;
            }
        }

        // Buscar un espacio disponible en el arreglo de cuentas
        for (int i = 0; i < cuentas.length; i++) {
            if (cuentas[i] == null) {
                System.out.print("Ingrese el nombre del usuario: ");
                String nombreUsuario = scanner.nextLine();
                System.out.print("Ingrese la contraseña: ");
                String password = scanner.nextLine();

                // Crear la nueva cuenta
                cuentas[i] = new EmailAccount(direccionEmail, password, nombreUsuario);
                accountActual = cuentas[i];
                menuPrincipal();
                return;
            }
        }

        System.out.println("No hay espacio disponible para crear más cuentas. Volviendo al Menú Principal.");
    }

    // Función para el Menú Principal
    private static void menuPrincipal() {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n----- MENÚ PRINCIPAL -----");
            System.out.println("1. VER MI INBOX");
            System.out.println("2. MANDAR CORREO");
            System.out.println("3. LEER UN CORREO");
            System.out.println("4. LIMPIAR MI INBOX");
            System.out.println("5. CERRAR SESION");
            System.out.println("0. SALIR");

            System.out.print("Seleccione una opción: ");
            opcion = scanner.nextInt();
            scanner.nextLine(); // Limpiar el buffer de entrada

            switch (opcion) {
                case 1:
                    verMiInbox();
                    break;
                case 2:
                    mandarCorreo();
                    break;
                case 3:
                    leerCorreo();
                    break;
                case 4:
                    limpiarMiInbox();
                    break;
                case 5:
                    cerrarSesion();
                    break;
                case 0:
                    System.out.println("Regresando a Menú Principal");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 0);
    }

    // Función para ver el inbox de la cuenta actual
    private static void verMiInbox() {
        if (accountActual != null) {
            accountActual.printInbox();
        } else {
            System.out.println("No ha iniciado sesión. Por favor, inicie sesión primero.");
        }
    }

    // Función para enviar un correo desde la cuenta actual
    private static void mandarCorreo() {
        if (accountActual != null) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Ingrese la dirección del destinatario: ");
            String destinatario = scanner.nextLine();
            System.out.print("Ingrese el asunto del correo: ");
            String asunto = scanner.nextLine();
            System.out.print("Ingrese el contenido del correo: ");
            String contenido = scanner.nextLine();

            Email correo = new Email(accountActual.getDireccionEmail(), asunto, contenido);

            for (EmailAccount cuenta : cuentas) {
                if (cuenta != null && cuenta.getDireccionEmail().equals(destinatario)) {
                    if (cuenta.recibirEmail(correo)) {
                        System.out.println("Correo enviado con éxito.");
                    } else {
                        System.out.println("No se pudo enviar el correo. El inbox del destinatario está lleno.");
                    }
                    return;
                }
            }

            System.out.println("No se pudo enviar el correo. La dirección de email no existe en el sistema.");
        } else {
            System.out.println("No ha iniciado sesión. Por favor, inicie sesión primero.");
        }
    }

    // Función para leer un correo de la cuenta actual
    private static void leerCorreo() {
        if (accountActual != null) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Ingrese la posición del correo a leer: ");
            int posicion = scanner.nextInt();
            accountActual.leerEmail(posicion);
        } else {
            System.out.println("No ha iniciado sesión. Por favor, inicie sesión primero.");
        }
    }

    // Función para limpiar el inbox de la cuenta actual
    private static void limpiarMiInbox() {
        if (accountActual != null) {
            accountActual.borrarLeidos();
            System.out.println("Inbox limpiado. Correos leídos eliminados.");
        } else {
            System.out.println("No ha iniciado sesión. Por favor, inicie sesión primero.");
        }
    }

    // Función para cerrar la sesión
    private static void cerrarSesion() {
        accountActual = null;
        System.out.println("Sesión cerrada. Volviendo al Menú Principal.");
    }  
}
