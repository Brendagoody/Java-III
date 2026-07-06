package agregacaopoo;

public class Vendas {
    Cliente cli = new Cliente();
    Produto prod= new Produto();
    Vendedor vend = new Vendedor();
    
    void realizaVenda (){
        cli.grana = cli.grana - prod.preco;
        vend.comissao = vend.comissao + (prod.preco * 0.1);
        cli.compra();
        prod.vendeu();
        vend.vendeu();
    }
    
    
    
}
