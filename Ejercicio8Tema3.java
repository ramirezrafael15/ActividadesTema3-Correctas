import java.util.Scanner;

public class Ejercicio8Tema3 {
    static void main() {
        //Introducción
        Scanner sc = new Scanner(System.in);
        int numeroperfecto;
        int suma = 0;

        //Desarrollo
        System.out.println("Hola, introduce un número y te diré si es perfecto o no");
        numeroperfecto = sc.nextInt();
        for (int i=1; i<numeroperfecto; i++){
            if (numeroperfecto % i == 0){
                suma += i;
            }
        }
        //Desenlace
        if (suma == numeroperfecto){
            System.out.println("Es un número perfecto");
        }else{
            System.out.println("No es un número perfecto");
        }
        sc.close();
    }
}
