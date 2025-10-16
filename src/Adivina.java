import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Adivina {
    public static void main(String[] args) {
        int secret = new Random().nextInt(9) + 1, num;
        System.out.print("Dime un número del 1 al 10: ");
        num = escanear();
        while (num != secret) {
            if (num < secret)
                System.out.print("Un poco más: ");
            else
                System.out.print("Un poco menos: ");
            num = escanear();
        }
        System.out.println("\n¡Acertaste!");
    }

    private static int escanear() {
        int num = 0;
        boolean invalid;
        Scanner sc = new Scanner(System.in);
        do {
            invalid = false;
            try {
                num = sc.nextInt();
                if (num < 1 || num > 10) {
                    System.out.print("¿Tú qué no entiendes de \"del 1 al 10\"? ");
                    invalid = true;
                }
            } catch (InputMismatchException e) {
                System.out.print("¿Tus padres son hermanos? ");
                sc.next();
                invalid = true;
            }
        } while (invalid);
        return num;
    }
}
