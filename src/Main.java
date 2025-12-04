import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] temps = new double[7];
        for (int i = 0; i < 7; i++) {
            System.out.print("Temperatura día " + (i + 1) + ": ");
            temps[i] = sc.nextDouble();
        }

        double suma = 0;
        for (double t : temps) suma += t;
        double promedio = suma / 7;

        int diaCaliente = 0, diaFrio = 0;
        for (int i = 1; i < 7; i++) {
            if (temps[i] > temps[diaCaliente]) diaCaliente = i;
            if (temps[i] < temps[diaFrio]) diaFrio = i;
        }

        int sobreProm = 0;
        for (double t : temps) if (t > promedio) sobreProm++;

        System.out.println(" RESULTADOS  ");
        System.out.println("Promedio semanal: " + promedio);
        System.out.println("Día más caliente: " + (diaCaliente + 1));
        System.out.println("Día más frío: " + (diaFrio + 1));
        System.out.println("Días sobre el promedio: " + sobreProm);
    }
}
