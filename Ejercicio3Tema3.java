import java.util.Scanner;

public class Ejercicio3Tema3 {
    static void main() {
        int lengua;
        int mates;
        int ingles;
        int historia;
        int PE;
        int promedio;
        Scanner sc = new Scanner(System.in);

        //Desarrollo
        System.out.println("Introduce tus notas, del 1-100");
        System.out.println("Introduce tu nota de lengua");
        lengua = sc.nextInt();

        if (lengua <0 || lengua >100){
            System.out.println("ERROR");
        }
        System.out.println("Introduce tu nota de matemáticas");
        mates = sc.nextInt();
        if (mates <0 || mates >100){
            System.out.println("ERROR");
        }
        System.out.println("Introduce tu nota de inglés");
        ingles = sc.nextInt();
        if (ingles <0 || ingles >100){
            System.out.println("ERROR");
        }
        System.out.println("Introduce tu nota de historia");
        historia = sc.nextInt();
        if (historia <0 || historia >100){
            System.out.println("ERROR");
        }
        System.out.println("Introduce tu nota de PE");
        PE = sc.nextInt();
        if (PE <0 || PE >100){
            System.out.println("ERROR");
        }

        promedio = (lengua + mates + ingles + historia + PE) / 5;
        System.out.println("Tu nota media es de: " + promedio);

        if (promedio >= 90 && promedio <= 100) {
            System.out.println("Su calificación: A");
        } else if (promedio >= 80 && promedio <= 89) {
            System.out.println("Su calificación: B");
        } else if (promedio >= 70 && promedio <= 79) {
            System.out.println("Su calificación: C");
        } else if (promedio >= 60 && promedio <= 69) {
            System.out.println("Su calificación: D");
        }else if (promedio< 60 && promedio >= 0) {
            System.out.println("Su calificación: F");
        }
        sc.close();
    }
}
