package calculadorabeta;

public class CalculadoraBeta {

    public static void main(String[] args) {
        int a = 20;
        int b = 10;

        double soma = a + b;
        System.out.println("Soma: " + soma); //concatenação = variação + texto

        double sub = a - b;
        System.out.println("Subtração: " + sub);

        double mult = a * b;
        System.out.println("Multiplicação: " + mult);
        
        double div = a / b * 9;
        System.out.println("Divisão: " + div);
    }
}
