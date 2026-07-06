package anonimapoo;

public class AnonimaPOO {

    void apresentar(){
        System.out.println("Sou uma funcionária");
    }
    public static void main(String[] args) {
        AnonimaPOO dir = new AnonimaPOO (){
            @Override
            void apresentar(){
                System.out.println("Sou uma diretora");
            }
        };
        
        dir.apresentar();
    }
}
