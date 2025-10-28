import java.util.Scanner;

public class Ejercicio9Tema3 {
    static void main() {
        //Introducción
        Scanner sc = new Scanner(System.in);
        double numero1;
        double numero2;
        String operador;
        double resultado = 0;
        double base;
        double exponente;
        int nfactorial;

        //Desarrollo
        System.out.println("----Calculadora----");
        System.out.println("Las operaciones disponibles son: ");
        System.out.println("SUMAR = +");
        System.out.println("RESTAR = -");
        System.out.println("MULTIPLICAR = *");
        System.out.println("DIVIDIR = /");
        System.out.println("RAÍZ CUADRADA = r");
        System.out.println("FACTORIAL = f");
        System.out.println("POTENCIAS = p");
        System.out.println("\n\n");

        System.out.println("Introduce el operador que deseas");
        operador = sc.next();

        switch (operador){
            case "+":
                System.out.println("Introduce el primer número");
                numero1 = sc.nextDouble();
                System.out.println("Introduce el segundo número");
                numero2 = sc.nextDouble();
                resultado = numero1 + numero2;
                System.out.println("El resultado de la suma es: " + resultado);
                break;

            case "-":
                System.out.println("Introduce el primer número");
                numero1 = sc.nextDouble();
                System.out.println("Introduce el segundo número");
                numero2 = sc.nextDouble();
                resultado = numero1 - numero2;
                System.out.println("El resultado de la resta es: " + resultado);
                break;

            case "*":
                System.out.println("Introduce el primer número");
                numero1 = sc.nextDouble();
                System.out.println("Introduce el segundo número");
                numero2 = sc.nextDouble();
                resultado = numero1 * numero2;
                System.out.println("El resultado de la multiplicación es: " + resultado);
                break;

            case "/":
                System.out.println("Introduce el primer número");
                numero1 = sc.nextDouble();
                System.out.println("Introduce el segundo número");
                numero2 = sc.nextDouble();
                if (numero2==0){
                    System.out.println("ERROR, no se puede dividir entre 0");
                }
                else {
                    resultado = numero1 / numero2;
                    System.out.println("El resultado de la división es: " + resultado);
                }
                break;

            case "r":
                System.out.println("Introduce un número");
                numero1 = sc.nextDouble();
                if (numero1<0){
                    System.out.println("ERROR, no se puede calcular la raíz de un número negativo");
                }
                else {
                    resultado = Math.pow(numero1, 0.5);
                    System.out.println("El resultado de la raíz cuadrada es: " + resultado);
                }
                break;

            case "p":
                System.out.println("Introduce la base");
                base = sc.nextDouble();
                System.out.println("Introduce el exponente");
                exponente = sc.nextDouble();
                //COMPROBAR
                if (base==0 && exponente<=0){
                    System.out.println("ERROR, no se puede calcular la potencia de base 0 y exponente negativo");
                } else if (exponente<=0) {
                    System.out.println("ERROR, no se puede calcular la potencia si el exponente es negativo");
                }else
                resultado = Math.pow(base, exponente);
                System.out.println("El resultado de la potencia es: " + resultado);
                break;

            case "f":
                System.out.print("Introduce un número entero positivo: ");
                nfactorial = sc.nextInt();
                if (nfactorial < 0) {
                    System.out.println("ERROR: No se puede calcular el factorial de un número negativo");
                } else {
                    int factorial = 1;
                    for (int i = 1; i <= nfactorial; i++) {
                        factorial *= i;
                    }
                    System.out.println("El factorial de " + nfactorial + " es: " + factorial);
                }
                break;
        }
        sc.close();
    }
}
