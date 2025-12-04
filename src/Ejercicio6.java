import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] horas = new double[14];

        for (int i = 0; i < 14; i++) {
            System.out.print("Horas día " + (i + 1) + ": ");
            horas[i] = sc.nextDouble();
        }

        double total = 0;
        for (double h : horas) total += h;

        int dias8 = 0;
        for (double h : horas) if (h > 8) dias8++;

        int diaMin = 0;
        for (int i = 1; i < 14; i++)
            if (horas[i] < horas[diaMin]) diaMin = i;

        System.out.println(" RESULTADOS ");
        System.out.println("Total horas: " + total);
        System.out.println("Días > 8 horas: " + dias8);
        System.out.println("Día con menos trabajo: Día " + (diaMin + 1));
    }
}
