/* Exemplo de uso de base interna*/

package classeexterna;

public class ClasseExterna {

    private String texto1= "Mensagem Externa";
    
    public class ClasseInterna {
        private String texto2 = "Mensagem Interna!";
        
        void mensagem(){
            System.out.println(texto1);
            System.out.println(texto2);
        }
    }
    public static void main(String[] args) {
        ClasseExterna ce = new ClasseExterna();
        ClasseInterna ci = ce.new ClasseInterna();
        ci.mensagem();   
    }
}
