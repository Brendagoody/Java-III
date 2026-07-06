
package abstrataspoo;

public class AbstratasPOO {

    public static void main(String[] args) {
        
        Animal a1 = new Cachorro();
        a1.nome = "Hanna";
        a1.especie = "Gostosa";
        a1.apresentar();
        a1.fazerSom();
        
        Animal a2 = new Gato();
        a2.nome = "Buck";
        a2.especie = "Cherôso";
        a2.apresentar();
        a2.fazerSom();
    }
}
