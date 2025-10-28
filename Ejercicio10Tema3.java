import java.util.Scanner;

public class Ejercicio10Tema3 {
    static void main() {

        //Introducción
        double lengua;
        double pesolengua;
        double matematicas;
        double pesomatematicas;
        double ingles;
        double pesoingles;
        double historia;
        double pesohistoria;
        double biologia;
        double pesobiologia;
        double educacionfisica;
        double pesoeducacionfisica;
        double notapromedio = 0;
        double sumapesos;
        Scanner sc = new Scanner(System.in);

        //Desarrollo
        System.out.println("Introduce tu calificación en lengua: ");
        lengua = sc.nextDouble();
        System.out.println("Ahora introduce el peso de la materia de legua: ");
        pesolengua = sc.nextDouble();

        System.out.println("Introduce tu calificación en matemáticas: ");
        matematicas = sc.nextDouble();
        System.out.println("Ahora introduce el peso de la materia de matemáticas: ");
        pesomatematicas = sc.nextDouble();

        System.out.println("Introduce tu calificación en inglés: ");
        ingles = sc.nextDouble();
        System.out.println("Ahora introduce el peso de la materia de inglés: ");
        pesoingles = sc.nextDouble();

        System.out.println("Introduce tu calificación en historia: ");
        historia = sc.nextDouble();
        System.out.println("Ahora introduce el peso de la materia de historia: ");
        pesohistoria = sc.nextDouble();

        System.out.println("Introduce tu calificación en biología: ");
        biologia = sc.nextDouble();
        System.out.println("Ahora introduce el peso de la materia de biología: ");
        pesobiologia = sc.nextDouble();

        System.out.println("Introduce tu calificación en educación física: ");
        educacionfisica = sc.nextDouble();
        System.out.println("Ahora introduce el peso de la materia de educación física: ");
        pesoeducacionfisica = sc.nextDouble();

        sumapesos = pesolengua + pesomatematicas + pesoingles + pesohistoria + pesobiologia + pesoeducacionfisica;

        if (sumapesos == 100) {
            notapromedio = (lengua * pesolengua / 100) + (matematicas * pesomatematicas / 100) + (ingles * pesoingles / 100) + (historia * pesohistoria / 100) + (biologia * pesobiologia / 100) + (educacionfisica * pesoeducacionfisica / 100);
            System.out.println("Tu nota promedio es de: " + notapromedio + "%");

            if (notapromedio > 60) {
                System.out.println("¡¡¡Has aprobado!!!");
            } else {
                System.out.println("No has aprobado. Ánimo para la recuperación");
            }
        }else{
                System.out.println("ERROR, ya que los pesos no suman un 100%");
        }
        sc.close();
    }
}
