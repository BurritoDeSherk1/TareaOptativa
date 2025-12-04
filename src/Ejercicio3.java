import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de estudiantes: ");
        int N = sc.nextInt();
        sc.nextLine();

        String[] nombres = new String[N];
        double[] notas = new double[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();
            System.out.print("Nota: ");
            notas[i] = sc.nextDouble();
            sc.nextLine();
        }

        double suma = 0;
        for (double n : notas) suma += n;
        double promedio = suma / N;

        int mejor = 0;
        for (int i = 1; i < N; i++)
            if (notas[i] > notas[mejor]) mejor = i;

        System.out.println(" RESULTADOS ");
        System.out.println("Promedio del curso: " + promedio);
        System.out.println("Mejor estudiante: " + nombres[mejor] + " (" + notas[mejor] + ")");
        System.out.println("Estudiantes con nota < 3.0:");
        for (int i = 0; i < N; i++)
            if (notas[i] < 3.0)
                System.out.println(" - " + nombres[i]);
    }
}
