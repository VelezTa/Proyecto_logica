import java.util.Scanner;
public class sistema_acceso {

    private String usuario = "erika123";
    private String contra = "contrasena123";
    private int pin = 1234;

    public static void main(String[] args) {
        sistema_acceso sistema = new sistema_acceso();
        sistema.iniciar();  
    }

    public void iniciar() {
        Scanner lea = new Scanner(System.in);

        System.out.print("Ingresa tu nombre de usuario: ");
        String usuarioIngresado = lea.nextLine();

        System.out.print("Ingresa tu contraseña: ");
        String contrasenaIngresada = lea.nextLine();

        System.out.print("Ingresa tu tipo de usuario (estudiante/admin): ");
        String tipoUsuario = lea.nextLine();

        if (usuarioIngresado.equals(usuario) && contrasenaIngresada.equals(contra)) {
            System.out.print("Ingresa tu PIN de seguridad: ");
            int pinIngresado = lea.nextInt();

            if (pinIngresado == pin) {
                System.out.println("¡Acceso concedido!");

                if (tipoUsuario.equalsIgnoreCase("estudiante")) {
                    estudiante estudiante = new estudiante();
                    estudiante.calcularPromedio(); 

                } else if (tipoUsuario.equalsIgnoreCase("admin")) {
                    System.out.println("Bienvenido administrador. Puedes revisar el sistema.");
                }

            } else {
                System.out.println("PIN incorrecto. Acceso denegado.");
            }
        } else {
            System.out.println("Usuario o contraseña incorrectos. Acceso denegado.");
        }
    }

}
