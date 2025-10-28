import java.util.Scanner;

public class Act1T3 {
    static void main() {
        //Introducción
        String usuario;
        String contrasena;
        Scanner sc = new Scanner(System.in);

        //Desarrollo
        System.out.println("Nombre de usuario: ");
        usuario = sc.nextLine();
        System.out.println("Contraseña: ");
        contrasena = sc.nextLine();

        if (usuario.equals("admin") && contrasena.equals("1234")){
            System.out.println("Has accedido como administrador");
        }
        else if (usuario.equals("user")&& contrasena.equals("abcd")) {
            System.out.println("Has accedido como usuario normal");
        }
        else if (usuario.equals("guest")&& contrasena.equals("xyz")){
            System.out.println("Has accedido como invitado");
        }
        else {
            System.out.println("Acceso denegado");
        }
        sc.close();
    }
}
