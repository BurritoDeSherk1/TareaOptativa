import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos días tiene el mes? (máx 31): ");
        int dias = sc.nextInt();

        double[] ventas = new double[dias];

        for (int i = 0; i < dias; i++) {
            System.out.print("Ventas día " + (i + 1) + ": ");
            ventas[i] = sc.nextDouble();
        }

        double total = 0;
        for (double v : ventas) total += v;

        int diaMax = 0;
        for (int i = 1; i < dias; i++) {
            if (ventas[i] > ventas[diaMax]) diaMax = i;
        }

        double sumaFds = 0, sumaLab = 0;
        int contFds = 0, contLab = 0;

        for (int i = 0; i < dias; i++) {
            int diaSemana = (i + 1) % 7;
            if (diaSemana == 6 || diaSemana == 0) {
                sumaFds += ventas[i];
                contFds++;
            } else {
                sumaLab += ventas[i];
                contLab++;
            }
        }

        double promFds = contFds > 0 ? sumaFds / contFds : 0;
        double promLab = contLab > 0 ? sumaLab / contLab : 0;

        System.out.println(" RESULTADOS ");
        System.out.println("Total de ventas: " + total);
        System.out.println("Día con mayores ventas: " + (diaMax + 1));
        System.out.println("Promedio fines de semana: " + promFds);
        System.out.println("Promedio días laborales: " + promLab);
    }
}
