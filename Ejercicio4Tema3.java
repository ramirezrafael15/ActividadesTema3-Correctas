import java.util.Scanner;

public class Ejercicio4Tema3 {
    static void main() {
        //Introducción
        int dia;
        int mes;
        int ano;
        int diasmes;
        Scanner sc = new Scanner(System.in);

        //Desarrollo
        System.out.println("Introduce el día");
        dia = sc.nextInt();
        System.out.println("Ahora introduce el mes");
        mes = sc.nextInt();
        System.out.println("Y por último introduce el año");
        ano = sc.nextInt();

        boolean anobisiesto;
        if ((ano % 4==0 && ano % 100 !=0) || (ano % 400==0)){
            anobisiesto = true;
        }
        else{
            anobisiesto = false;
        }

        switch (mes){
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                diasmes = 31;
                break;

            case 4: case 6: case 9: case 11:
                diasmes = 30;
                break;

            case 2:
                if (anobisiesto) {
                    diasmes = 29;
                }else{
                    diasmes = 28;
                }
                break;
            default:
                diasmes = 0;
        }
        if (mes < 1 || mes > 12) {
            System.out.println("La fecha introducida no es válida.");
        } else if (dia < 1 || dia > diasmes) {
            System.out.println("La fecha introducida no es válida.");
        }
        else {
            System.out.println("La fecha introducida es correcta");

        }
        sc.close();
    }
}
