import java.util.Arrays;
import java.util.Scanner;

public class logicaprogramacion {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {

            System.out.print("Ingresa el primer número: ");
            double num1 = scanner.nextDouble();

            System.out.print("Ingresa el segundo número: ");
            double num2 = scanner.nextDouble();

            System.out.print("Ingresa el tercer número: ");
            double num3 = scanner.nextDouble();

            if (num1 == num2 && num2 == num3) {
                System.out.println("Los números son iguales.");
            }

            double[] numeros = {num1, num2, num3};
            Arrays.sort(numeros);

            double menor = numeros[0];
            double centro = numeros[1];
            double mayor = numeros[2];

            System.out.println("De mayor a menor: " + mayor + ", " + centro + ", " + menor);
            System.out.println("De menor a mayor: " + menor + ", " + centro + ", " + mayor);

            System.out.println("Mayor: " + mayor + " | Centro: " + centro + " | Menor: " + menor);

        } catch (Exception e) {
            System.out.println("Error: Por favor ingresa solo números válidos.");
        } finally {
            scanner.close();
        }
    }
}
