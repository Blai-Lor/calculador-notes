public class Main {
    public static void main(String[] args) {
        double[] nota = {7, 8, 6};
        double suma = 0;

        for (double n : nota) {
            suma += n;
        }

        double media = suma / nota.length;

        System.out.println("La media es: " + media);
    }
}

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce una nota:");
        double nota = sc.nextDouble();

        System.out.println("La nota introducida es: " + nota);

        sc.close();

public class Main {
    public static void main(String[] args) {
        double media = 6.5;

        if (media >= 5) {
            System.out.println("Aprovat");
        } else {
            System.out.println("Suspès");
        }
    }
}

