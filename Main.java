import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double suma = 0;
        int cantidadNotas = 3;

        for (int i = 0; i < cantidadNotas; i++) {
            System.out.println("Introduce la nota " + (i + 1) + ":");
            double nota = sc.nextDouble();
            suma += nota;
        }

        double media = suma / cantidadNotas;

        System.out.println("La media es: " + media);

        if (media >= 5) {
            System.out.println("Aprobado");
        } else {
            System.out.println("Suspenso");
        }

        sc.close();
    }
}
