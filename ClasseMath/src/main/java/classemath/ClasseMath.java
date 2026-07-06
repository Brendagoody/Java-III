package classemath;
import java.util.Scanner;

public class ClasseMath {

    public static void main(String[] args) {

     Scanner scan = new Scanner (System.in);
        System.out.println("Digite um número: ");
        double x = scan.nextDouble();
        System.out.println("Digite outro número:");
        double y = scan.nextDouble();
        
        System.out.println("Arredndando X para cima: " +Math.ceil(x));
        System.out.println("Arredondando X para baixo: " +Math.floor(x));
        System.out.println("X elevado a Y: " +Math.pow(x, y));
        System.out.println("Raiz quadrada de X: " +Math.sqrt(x));
        System.out.println("Raiz cúbica de X: " +Math.cbrt(x));
        System.out.println("Maior valor entre o X e Y: " +Math.max(x, y));
        System.out.println("Menor valor entre o X e Y: " +Math.min(x, y));
    }
}
