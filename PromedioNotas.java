import java.util.Scanner;

public class PromedioNotas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

     
        System.out.print("¿Cuántas calificaciones deseas ingresar? ");
        int n = sc.nextInt();

        double[] notas = new double[n];  
        double suma = 0;

      
        for (int i = 0; i < n; i++) {
            System.out.print("Ingresa la nota " + (i + 1) + ": ");
            notas[i] = sc.nextDouble();
            suma += notas[i];
        }

        
        double promedio = suma / n;

    
        double max = notas[0];
        double min = notas[0];

        for (int i = 1; i < n; i++) {
            if (notas[i] > max) {
                max = notas[i];
            }
            if (notas[i] < min) {
                min = notas[i];
            }
        }

       
        System.out.println("\nResultados:");
        System.out.println("Promedio: " + promedio);
        System.out.println("Nota más alta: " + max);
        System.out.println("Nota más baja: " + min);

        sc.close();
    }
}
