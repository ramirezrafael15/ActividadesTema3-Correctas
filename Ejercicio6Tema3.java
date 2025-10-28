import java.util.Scanner;

public class Ejercicio6Tema3 {
    static void main() {
        //Introducción
        double ingresosanuales;
        double impuesto = 0;
        double cantidadresta;
        int dependientes;
        Scanner sc = new Scanner(System.in);

        //Desarrollo
        System.out.println("Introduce tus ingresos anuales.");
        ingresosanuales = sc.nextDouble();

        System.out.println("Ahora introduce el número de dependientes que tienes.");
        dependientes = sc.nextInt();


        if (ingresosanuales < 20000){
            impuesto = ingresosanuales * 0.05;
            System.out.println("Al ingresar menos de 20000€ al año, tus impuestos a pagar serán del 5%, es decir: " + impuesto + "€");
        } else if (ingresosanuales >= 20000 && ingresosanuales <= 40000) {
            impuesto = ingresosanuales * 0.1;
            System.out.println("Al ingresar entre 20000€ y 40000€ al año, tus impuestos a pagar serán del 10%, es decir: " + impuesto + "€");
        } else if (ingresosanuales >= 40000 && ingresosanuales <= 80000) {
            impuesto = ingresosanuales * 0.2;
            System.out.println("Al ingresar entre 40000€ y 80000€ al año, tus impuestos a pagar serán del 20%, es decir: " + impuesto + "€");
        } else if (ingresosanuales > 80000) {
            impuesto = ingresosanuales * 0.3;
            System.out.println("Al ingresar más de 80000€ al año, tus impuestos a pagar serán del 30%, es decir: " + impuesto +"€");
        }

        if (dependientes > 3){
            cantidadresta = impuesto * 0.05;
            impuesto = impuesto - cantidadresta;
            System.out.println("Al tener más de 3 dependientes se reduciran tus impuestos un 5%, por lo tanto tus impuestos serán de: " + impuesto + "€");
        }
        sc.close();
    }
}
