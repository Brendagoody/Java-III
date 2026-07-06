package agregacaopoo;

public class AgregacaoPOO {

    public static void main(String[] args) {
        Vendas v1 = new Vendas();
        v1.cli.grana = 500;
        v1.prod.nome = "Camiseta";
        v1.prod.preco = 245;
        v1.vend.comissao = 77;
        v1.realizaVenda();
    }
}
