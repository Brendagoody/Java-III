package composicaopoo;

public class ComposicaoPOO {

    public static void main(String[] args) {
        Conta c1 = new Conta();
        c1.cli.titular = "Brenda";
        c1.cli.cpf = "380.242.908-71";       
        c1.cli.dataNasc = "04/05/2001";
        c1.agencia = 1234;
        c1.contaCorrente = "0946578-5";
        c1.abrirConta();
        
        c1.op.valorDeposito = 2345.00f;
        c1.op.depositar();
        
        c1.op.valorSaque = 645.30f;
        c1.op.sacar();
        c1.consutaSaldo();
                
    }
}
