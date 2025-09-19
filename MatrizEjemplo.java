import java.util.Scanner;

public class MatrizEjemplo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        
        int filas = 3, columnas = 2;
        int[][] matriz = new int[filas][columnas];
        
   
        System.out.println("Ingresa los valores de la matriz:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print("Elemento [" + i + "][" + j + "]: ");
                matriz[i][j] = sc.nextInt();
            }
        }
        
       
        System.out.println("\nLa matriz ingresada es:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); 
        }
        
        sc.close();
    }
}
