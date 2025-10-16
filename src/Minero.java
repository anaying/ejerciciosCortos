import java.util.InputMismatchException;
import java.util.Scanner;

public class Minero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bloques;
        System.out.print("¿Cuántos bloques quieres picar? ");
        try {
            bloques = sc.nextInt();
            for (int i = 1; i <= bloques; i++) {
                System.out.print("\nPicando bloque " + i);
                Thread.sleep(1000);
                System.out.print(".");
                Thread.sleep(1000);
                System.out.print(".");
                Thread.sleep(1000);
                System.out.print(".");
                Thread.sleep(1000);
            }
            System.out.println("\n\n¡Has terminado de picar " + bloques + " bloques!");
        } catch (InputMismatchException e) {
            System.out.println("Pos nada, chao.");
        } catch (InterruptedException e) {
            System.err.println("Se ha roto el pico.");
        }
        sc.close();
    }
}
