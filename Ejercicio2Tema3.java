import java.util.Scanner;

public class Ejercicio2Tema3 {
    static void main() {
        //Introducción
        int adicional=500;
        double precio;
        String cliente;
        double precioconoferta;
        double descuentoadicional;
        double descuento;
        double precioadicional;
        Scanner sc = new Scanner(System.in);

        //Desarrollo
        System.out.println("Hazme saber el tipo de cliente que eres");
        cliente = sc.nextLine();
        System.out.println("Hazme saber el precio del producto");
        precio = sc.nextDouble();

        if (cliente.equalsIgnoreCase("regular")){
            descuento = (precio * 0.05);
            precioconoferta = (precio - descuento);
            System.out.println("Has obtenido un descuento del 5%");
            System.out.println("Por lo tanto el precio será de: " + precioconoferta);

        } else if (cliente.equalsIgnoreCase("premium")) {
            descuento = (precio * 0.1);
            precioconoferta = (precio - descuento);
            System.out.println("Has obtenido un descuento del 10%");
            System.out.println("Por lo tanto el precio será de: " + precioconoferta);

        } else if (cliente.equalsIgnoreCase("VIP")){
            descuento = (precio * 0.2);
            precioconoferta = (precio - descuento);
            System.out.println("Has obtenido un descuento del 20%");
            System.out.println("Por lo tanto el precio será de: " + precioconoferta);
            if (precio>adicional){
                descuentoadicional = (precioconoferta * 0.05);
                precioadicional = (precioconoferta - descuentoadicional);
                System.out.println("Tambien has obtenido un descuento adicional del 5%, por lo tanto el precio será de: " + precioadicional);
            }
        }else{
            System.out.println("Tipo de cliente no válido");
        }
        sc.close();
    }
}

