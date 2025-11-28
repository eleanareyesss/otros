
package Reyes_Eleana_E2;
public class Email {
    // Atributos
    private String remitente;
    private String asunto;
    private String contenido;
    private boolean leido;

    // Constructor
    public Email(String remitente, String asuntoEmail, String contenidoEmail) {
        this.remitente = remitente;
        asunto = asuntoEmail;
        this.contenido = contenidoEmail;
        leido = false; // Por default, el correo no ha sido leído
    }

    // Funciones get
    public String getRemitente() {
        return remitente;
    }

    public String getAsunto() {
        return asunto;
    }

    public String getContenido() {
        return contenido;
    }

    public boolean isLeido() {
        return leido;
    }

    // Función para marcar el correo como leído
    public void marcarLeido() {
        leido = true;
    }

    // Función para imprimir los datos del email
    public void imprimirDatos() {
        System.out.println("DE: " + getRemitente());
        System.out.println("ASUNTO: " + getAsunto());
        
    }

    // Método main para probar la clase Email
   /* public static void main(String[] args) {
        // Crear un objeto Email
        Email miEmail = new Email("correo@dominio.com", "Hola", "Este es el contenido del correo.");

        // Imprimir los datos antes de marcar como leído
        System.out.println("Datos antes de marcar como leído:");
        miEmail.imprimirDatos();

        // Marcar el correo como leído
        miEmail.marcarLeido();

        // Imprimir los datos después de marcar como leído
        System.out.println("\nDatos después de marcar como leído:");
        miEmail.imprimirDatos();
    }*/
}

