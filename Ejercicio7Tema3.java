import java.util.Scanner;

public class Ejercicio7Tema3 {
    static void main() {
        //Introducción
        String jugador1;
        String jugador2;
        Scanner sc = new Scanner(System.in);

        //Desarrollo
        System.out.println("Vamos a jugar a piedra, papel, tijera, lagarto o Spock");
        System.out.println("Las opciones son las siguientes: ");
        System.out.println("\n piedra \n papel \n tijera, \n lagarto \n spock");

        System.out.println("Jugador número 1, introduce tu selección");
        jugador1 = sc.nextLine();

        System.out.println("Jugador número 2, introduce tu selección");
        jugador2 = sc.nextLine();

        //Reglas
        if (jugador1.equals(jugador2)) {
            System.out.println("Empate");
        } else {
            switch (jugador1) {
                case "piedra":
                    if (jugador2.equals("tijera")) {
                        System.out.println("Jugador 1 gana, ya que piedra aplasta tijera");
                    } else if (jugador2.equals("lagarto")) {
                        System.out.println("Jugador 1 gana ya que piedra aplasta lagarto");
                    }
                    break;
                case "tijera":
                    if (jugador2.equals("papel")) {
                        System.out.println("Jugador 1 gana, ya que tijeras cortan papel");
                    } else if (jugador2.equals("lagarto")) {
                        System.out.println("Jugador 1 gana, ya que tijeras decapitan lagarto");
                    }
                    break;

                case "papel":
                    if (jugador2.equals("piedra")) {
                        System.out.println("Jugador 1 gana, ya que papel cubre piedra");
                    } else if (jugador2.equals("spock")) {
                        System.out.println("Jugador 1 gana, ya que papel desautoriza spock");
                    }
                    break;

                case "lagarto":
                    if (jugador2.equals("spock")) {
                        System.out.println("Jugador 1 gana, ya que lagarto envenena spock");
                    } else if (jugador2.equals("papel")) {
                        System.out.println("Jugador 1 gana, ya que lagarto come papel");
                    }
                    break;

                case "spock":
                    if (jugador2.equals("tijera")) {
                        System.out.println("Jugador 1 gana, ya que spock rompe tijera");
                    } else if (jugador2.equals("piedra")) {
                        System.out.println("Jugador 1 gana, ya que spock vaporiza piedra");
                    }
                    break;
            }
        }
        if (jugador1.equals(jugador2)) {
            System.out.println("Empate");
        } else {
            switch (jugador2) {
                case "piedra":
                    if (jugador1.equals("tijera")) {
                        System.out.println("Jugador 2 gana, ya que piedra aplasta tijera");
                    } else if (jugador1.equals("lagarto")) {
                        System.out.println("Jugador 2 gana, ya que piedra aplasta lagarto");
                    }
                    break;
                case "tijera":
                    if (jugador1.equals("papel")) {
                        System.out.println("Jugador 2 gana, ya que tijeras cortan papel");
                    } else if (jugador1.equals("lagarto")) {
                        System.out.println("Jugador 2 gana, ya que tijeras decapitan lagarto");
                    }
                    break;

                case "papel":
                    if (jugador1.equals("piedra")) {
                        System.out.println("Jugador 2 gana, ya que papel cubre piedra");
                    } else if (jugador1.equals("spock")) {
                        System.out.println("Jugador 2 gana, ya que papel desautoriza spock");
                    }
                    break;

                case "lagarto":
                    if (jugador1.equals("spock")) {
                        System.out.println("Jugador 2 gana, ya que lagarto envenena spock");
                    } else if (jugador1.equals("papel")) {
                        System.out.println("Jugador 2 gana, ya que lagarto come papel");
                    }
                    break;

                case "spock":
                    if (jugador1.equals("tijera")) {
                        System.out.println("Jugador 2 gana, ya que spock rompe tijera");
                    } else if (jugador1.equals("piedra")) {
                        System.out.println("Jugador 2 gana, ya que spock vaporiza piedra");
                    }
                    break;
                }
            }
        sc.close();
        }
    }
