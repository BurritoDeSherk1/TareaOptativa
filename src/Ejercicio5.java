import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Nota estudiante " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
        }

        Arrays.sort(notas);
        double mediana = (notas[4] + notas[5]) / 2;

        double moda = notas[0];
        int maxReps = 1;
        for (int i = 0; i < 10; i++) {
            int reps = 0;
            for (int j = 0; j < 10; j++)
                if (notas[i] == notas[j]) reps++;
            if (reps > maxReps) {
                maxReps = reps;
                moda = notas[i];
            }
        }

        int aprob = 0;
        for (double n : notas)
            if (n >= 3.0) aprob++;

        System.out.println(" RESULTADOS ");
        System.out.println("Mediana: " + mediana);
        System.out.println("Moda: " + moda);
        System.out.println("Aprobados: " + aprob);
        System.out.println("Reprobados: " + (10 - aprob));

        System.out.println("\nHistograma:");
        for (double n : notas) {
            System.out.print(n + ": ");
            for (int i = 0; i < (int)n; i++) System.out.print("*");
            System.out.println();
        }
    }
}
