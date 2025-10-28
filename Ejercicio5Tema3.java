import java.util.Scanner;

public class Ejercicio5Tema3 {
    static void main() {
        //Introducción
        int primerlado;
        int segundolado;
        int tercerlado;
        Scanner sc = new Scanner(System.in);

        //Desarrollo
        System.out.println("Introduce la longitud del primer lado del triangulo");
        primerlado = sc.nextInt();
        System.out.println("Introduce la longitud del segundo lado del triangulo");
        segundolado = sc.nextInt();
        System.out.println("Introduce la longitud del tercer lado del triangulo");
        tercerlado = sc.nextInt();

        if (primerlado+segundolado>tercerlado &&
            primerlado+tercerlado>segundolado&&
            segundolado+tercerlado>primerlado) {

            if (primerlado == segundolado && segundolado == tercerlado) {
                System.out.println("Estamos ente un triángulo equilátero");
            } else if ((primerlado == segundolado) || (segundolado == tercerlado) || (primerlado == tercerlado)) {
                System.out.println("Estamos ente un triángulo isósceles");
            } else if ((primerlado != segundolado) && (segundolado != tercerlado) && (primerlado != tercerlado)) {
                System.out.println("Estamos ante un triángulo escaleno");
            }
        }else {
            System.out.println("No forma un triángulo, por lo tanto es invalido");
        }
        sc.close();
    }
}
