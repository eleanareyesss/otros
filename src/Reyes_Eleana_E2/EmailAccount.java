
package Reyes_Eleana_E2;
public class EmailAccount {
    // Atributos
    private String direccionEmail;
    private String password;
    private String nombreUsuario;
    private Email[] inbox;

    // Constructor
    public EmailAccount(String direccionEmail, String password, String nombreUsuario) {
        this.direccionEmail = direccionEmail;
        this.password = password;
        this.nombreUsuario = nombreUsuario;
        this.inbox = new Email[100];
    }

    // Funciones get
    public String getDireccionEmail() {
        return direccionEmail;
    }

    public String getPassword() {
        return password;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }
    
    public Email[] getInbox() {
        return inbox;
    }

    // Función para recibir un email
    public boolean recibirEmail(Email em) {
        for (int i = 0; i < inbox.length; i++) {
            if (inbox[i] == null) {
                inbox[i] = em;
                return true; // Email recibido y almacenado con éxito
            }
        }
        return false; // No hay espacio disponible en el inbox
    }

    // Función para imprimir el inbox
    public String printInbox() {
    StringBuilder contenidoInbox = new StringBuilder();

        for (int indice = 0; indice < inbox.length; indice++) {
            if (inbox[indice] != null) {
                contenidoInbox.append(indice + 1)
                    .append(" - ").append(inbox[indice].getRemitente())
                    .append(" - ").append(inbox[indice].getAsunto());

                if (inbox[indice].isLeido()) {
                    contenidoInbox.append(" - LEÍDO\n");
                } else {
                    contenidoInbox.append(" - SIN LEER\n");
                }
            }
        }

        int correosSinLeer = 0;
        int totalCorreos = 0;
        for (Email email : inbox) {
            if (email != null) {
                totalCorreos++;
                if (!email.isLeido()) {
                    correosSinLeer++;
                }
            }
        }

        contenidoInbox.append("Correos SIN LEER: ").append(correosSinLeer).append("\n");
        contenidoInbox.append("Total de CORREOS RECIBIDOS: ").append(totalCorreos).append("\n");

        return contenidoInbox.toString();
    }

    // Función para leer un email
    public String leerEmail(int pos) {
        StringBuilder contenidoCorreo = new StringBuilder();

    if (pos >= 1 && pos <= inbox.length) {
        int index = pos - 1;
        if (inbox[index] != null) {
            contenidoCorreo.append("De: ").append(inbox[index].getRemitente()).append("\n");
            contenidoCorreo.append("Asunto: ").append(inbox[index].getAsunto()).append("\n");
            contenidoCorreo.append("\n");
            contenidoCorreo.append(inbox[index].getContenido()).append("\n");

            // Marcar el correo como leído
            if (!inbox[index].isLeido()) {
                inbox[index].marcarLeido();
            }
        } else {
            contenidoCorreo.append("Correo No Existente.");
        }
    } else {
        contenidoCorreo.append("Posición incorrecta.");
    }

    // Devolver la cadena construida
    return contenidoCorreo.toString();
    }

    // Función para borrar correos leídos
    public void borrarLeidos() {
        for (int i = 0; i < inbox.length; i++) {
            if (inbox[i] != null && inbox[i].isLeido()) {
                inbox[i] = null;
            }
    }
    }

    // Método main para probar la clase EmailAccount
   /* public static void main(String[] args) {
        // Crear una cuenta de correo
        EmailAccount miCuenta = new EmailAccount("miCorreo@gmail.com", "miPassword", "Mi Nombre");

        // Crear algunos correos
        Email correo1 = new Email("remitente1@gmail.com", "Asunto 1", "Contenido del correo 1");
        Email correo2 = new Email("remitente2@gmail.com", "Asunto 2", "Contenido del correo 2");
        Email correo3 = new Email("remitente3@gmail.com", "Asunto 3", "Contenido del correo 3");

        // Recibir correos
        miCuenta.recibirEmail(correo1);
        miCuenta.recibirEmail(correo2);
        miCuenta.recibirEmail(correo3);

        // Imprimir el inbox
        miCuenta.printInbox();

        // Leer un correo
        miCuenta.leerEmail(2);

        // Imprimir el inbox después de leer un correo
        miCuenta.printInbox();

        // Borrar correos leídos
        miCuenta.borrarLeidos();

        // Imprimir el inbox después de borrar correos leídos
        miCuenta.printInbox();
    }*/
}

