package composicaopoo;

public class Operacoes {
    float saldo;
    float valorSaque;
    float valorDeposito;
    
    void depositar(){
        saldo = saldo + valorDeposito;
        System.out.println("Depositado com sucesso! ");
    }
    
    void sacar (){
    saldo = saldo - valorSaque;
        System.out.println("Sacado com sucesso! ");
    }
    
}
