import javax.swing.JOptionPane;

public class VariaveisOperadores {

    public static void mostrarMensagemBoasVindas(String nome){

        System.out.println("Bem vindo "+nome);
        System.out.println("Como vai você?");
    }
    public static void main(String [] args){
        String nomeLido = JOptionPane.showInputDialog("Digite seu nome");
        mostrarMensagemBoasVindas(nomeLido);
        int x = 10;
        System.out.println(nomeLido.charAt(0));
        System.out.println(nomeLido.charAt(4));
        char charactere = 'a';
        double altura = 1.77;
        float alturaFloat = 1.77f;
        boolean toCansado = true;
        int y = 15;
        // operadores aritméticos

        //soma
        System.out.println(x+y);
        //subtração
        System.out.println(y-x);
        //multiplicação
        System.out.println(x*y);
        //divisão
        System.out.println(y/x);
        //resto da divisão
        System.out.println(y%x);




    }
}
