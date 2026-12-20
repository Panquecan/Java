package String;

public class string {
    void main(){
        String nome = "João Ernesto da Silva";
        int tamanhoNome = nome.length();
        System.out.println("Meu nome é "+ nome);
        System.out.println("Ele tem " + tamanhoNome + " caracteres");
        String saudacao = "Bom dia amigo!";
        System.out.println(saudacao.toUpperCase()); //Bem animado
        System.out.println(saudacao.toLowerCase()); //Bem desanimado
        String alfabeto = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        System.out.println(alfabeto.indexOf("K")); //Onde fica o K
        System.out.println(alfabeto.charAt(7));
    }
}
