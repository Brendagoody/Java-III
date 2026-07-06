package composicaopoo;

public class Conta {
    int agencia;
    String contaCorrente;
    Cliente cli = new Cliente();
    Operacoes op = new Operacoes();
    
    void abrirConta(){
        System.out.println("Cliente: " +cli.titular);
        System.out.println("CPF: " +cli.cpf);
        System.out.println("Data Nasc: " +cli.dataNasc);
        System.out.println("Agência: "+agencia);
        System.out.println("C/C: " +contaCorrente);  
    }
    
    void consutaSaldo (){
        System.out.println("Cliente: " +cli.titular);
        System.out.println("Agência: "+agencia);
        System.out.println("C/C: " +contaCorrente);  
        System.out.printf("Saldo: R$ %.2f\n ", op.saldo);
    }
}
