import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese números separados por espacio: ");
        String[] partes = sc.nextLine().split(" ");

        int[] nums = new int[partes.length];
        for (int i = 0; i < partes.length; i++)
            nums[i] = Integer.parseInt(partes[i]);

        int mayor = nums[0], menor = nums[0], pares = 0, suma = 0;

        for (int n : nums) {
            if (n > mayor) mayor = n;
            if (n < menor) menor = n;
            if (n % 2 == 0) pares++;
            suma += n;
        }

        double prom = (double) suma / nums.length;
        int impares = nums.length - pares;

        System.out.println(" RESULTADOS ");
        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        System.out.println("Pares: " + pares);
        System.out.println("Impares: " + impares);
        System.out.println("Suma: " + suma);
        System.out.println("Promedio: " + prom);
    }
}
