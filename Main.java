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

