import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Número de productos: ");
        int N = sc.nextInt();
        sc.nextLine();

        String[] productos = new String[N];
        int[] cantidades = new int[N];

        for (int i = 0; i < N; i++) {
            System.out.print("Producto: ");
            productos[i] = sc.nextLine();
            System.out.print("Cantidad: ");
            cantidades[i] = sc.nextInt();
            sc.nextLine();
        }

        int mayor = 0, menor = 0, total = 0;
        for (int i = 0; i < N; i++) {
            if (cantidades[i] > cantidades[mayor]) mayor = i;
            if (cantidades[i] < cantidades[menor]) menor = i;
            total += cantidades[i];
        }

        System.out.println(" RESULTADOS ");
        System.out.println("Mayor stock: " + productos[mayor] + " (" + cantidades[mayor] + ")");
        System.out.println("Menor stock: " + productos[menor] + " (" + cantidades[menor] + ")");
        System.out.println("Total inventario: " + total);
        System.out.println("Productos críticos (<10):");
        for (int i = 0; i < N; i++)
            if (cantidades[i] < 10)
                System.out.println(" - " + productos[i] + ": " + cantidades[i]);
    }
}
