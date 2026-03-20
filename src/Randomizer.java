import java.util.Scanner;

/*
 * The game generates a random number, and the player has to guess it with hints (higher or lower).
 */

public class Randomizer {

    private static Scanner scanner = new Scanner(System.in);

    private static boolean controlChoice(int num, int max){
        if(num < 0 || num > max){
            return false;
        }
        return true;
    }

    private static int generateNum(int choice){
        if(choice == 1){
            return (int)(Math.random() * 11);
        }
        else if(choice == 2){
            return (int)(Math.random() * 51);
        }
        else return (int)(Math.random() * 101);
    }

    private static void result(int num, int numR){
        if(num > numR){
            System.out.println("Numero generato è piu' piccolo del numero: " + num);
        }
        else if(num < numR){
            System.out.println("Numero generato è piu' grande del numero: " + num);
        }
    }

    public static void main (String[] args){

        System.out.println("Inserisci quale livello vuoi fare:");
        System.out.println("1.Easy (0 - 10)");
        System.out.println("2.Medium (0 - 50)");
        System.out.println("3.Hard (0 - 100)");

        int choice = scanner.nextInt();

        while(controlChoice(choice, 3) == false){
            System.out.println("Scelta non valida\nRiprova: ");
            choice = scanner.nextInt();
        }

        int numR, num ;
        boolean scena = true;
        while(scena){
            numR = generateNum(choice);
            switch (choice){
                case 1:
                    System.out.println("Inserisci numero da 0 a 10");
                    num = scanner.nextInt();
                    while(num != numR){
                        while(controlChoice(num, 10) == false){
                            System.out.println("Devi inserire il numero da 0 a 10!!!\nRiprova: ");
                            num = scanner.nextInt();
                        }
                        result(num, numR);
                        num = scanner.nextInt();
                    }
                    System.out.println("Hai vinto!\nNumero generato e' " + numR);
                    scena = false;
                    break;

                case 2:
                    System.out.println("Inserisci numero da 0 a 50");
                    num = scanner.nextInt();
                    while(num != numR){
                        while(controlChoice(num, 50) == false){
                            System.out.println("Devi inserire il numero da 0 a 50!!!\nRiprova: ");
                            num = scanner.nextInt();
                        }
                        result(num, numR);
                        num = scanner.nextInt();
                    }
                    System.out.println("Hai vinto!\nNumero generato e' " + numR);
                    scena = false;
                    break;
                case 3:
                    System.out.println("Inserisci numero da 0 a 100");
                    num = scanner.nextInt();
                    while(num != numR){
                        while(controlChoice(num, 100) == false){
                            System.out.println("Devi inserire il numero da 0 a 100!!!\nRiprova: ");
                            num = scanner.nextInt();
                        }
                        result(num, numR);
                        num = scanner.nextInt();
                    }
                    System.out.println("Hai vinto!\nNumero generato e' " + numR);
                    scena = false;
                    break;
            }
        }
        scanner.close();
    }

}