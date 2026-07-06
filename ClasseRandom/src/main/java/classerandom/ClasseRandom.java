package classerandom;
import java.util.Random;

public class ClasseRandom {

    public static void main(String[] args) {
        
        Random aleatorio = new Random();
        for(int i = 0; i <= 10; i++){
        
            System.out.println("Valor " +i+ " = " +aleatorio.nextInt(100));
        }
    }
}
