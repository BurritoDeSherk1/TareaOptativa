import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de clientes: ");
        int N = sc.nextInt();
        sc.nextLine();

        String[] nombres = new String[N];
        int[] edades = new int[N];
        String[] ciudades = new String[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();
            System.out.print("Edad: ");
            edades[i] = sc.nextInt();
            sc.nextLine();
            System.out.print("Ciudad: ");
            ciudades[i] = sc.nextLine();
        }

        int joven = 0, viejo = 0, sumaEdad = 0;

        for (int i = 0; i < N; i++) {
            if (edades[i] < edades[joven]) joven = i;
            if (edades[i] > edades[viejo]) viejo = i;
            sumaEdad += edades[i];
        }

        double promEdad = (double) sumaEdad / N;

        System.out.print("Ciudad a filtrar: ");
        String buscar = sc.nextLine();

        System.out.println(" RESULTADOS ");
        System.out.println("Cliente más joven: " + nombres[joven] + " (" + edades[joven] + ")");
        System.out.println("Cliente mayor: " + nombres[viejo] + " (" + edades[viejo] + ")");
        System.out.println("Promedio de edad: " + promEdad);

        System.out.println("Clientes de " + buscar + ":");
        for (int i = 0; i < N; i++)
            if (ciudades[i].equalsIgnoreCase(buscar))
                System.out.println(" - " + nombres[i] + " (" + edades[i] + ")");
    }
}
