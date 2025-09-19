import java.util.Scanner;

public class NumerosMagicos {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Numeros: ");
        int num = scanner.nextInt();

        int resultado = num;
        while (resultado >= 10) {
            resultado = sumaDigitos(resultado);
        }

        if (resultado == 1) {
            System.out.println(num + " es un número mágico.");
        } else {
            System.out.println(num + " NO es un número mágico.");
        }

    }


    public static int sumaDigitos(int n) {
        int suma = 0;
        while (n > 0) {
            suma += n % 10;
            n /= 10;
        }
        return suma;

    }

}