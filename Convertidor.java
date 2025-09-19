import java.util.Scanner;
public class Convertidor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Ingrese segundos");
        int segundos = scanner.nextInt();
        double minutos = segundos* 0.016666667;
        double hora = minutos*0.0166667;
        

        System.out.println("segundos: "+ segundos+ "\n"+ " minutos: "+ minutos+ "\n"+ " horas: " + hora);



        scanner.close();
    }

}
