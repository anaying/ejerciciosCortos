import java.util.Random;
import java.util.Scanner;

public class Moneda {
    public static void main(String[] args) {
        enum moneda {cara, cruz}
        int cara = 0, cruz = 0, veces;
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Cuántos lanzamientos quieres hacer? ");
        try {
            veces = sc.nextInt();
            for (int i = 0; i < veces; i++) {
                if (rand.nextInt(moneda.values().length) == moneda.cara.ordinal())
                    cara++;
                else
                    cruz++;
            }
            System.out.println("\n\tNúmero de caras: " + cara + "\n\tNúmero de cruces: " + cruz);
        } catch (Exception e) {
            System.out.println("Pos nada, chao.");
        }
        sc.close();
    }
}