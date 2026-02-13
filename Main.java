import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce una nota:");
        double nota = sc.nextDouble();

        System.out.println("La nota introducida es: " + nota);

        sc.close();
    }
}
