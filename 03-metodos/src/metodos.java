public class metodos {
    static void cumprimento(String nome){
        System.out.println("Olá " + nome + " tudo bem com você?");
    }
    static void media(int x, int y){
        double med = (x+y)/2;
        System.out.println("A média entre "+ x +" e " + y + " é igual a " + (int)med);
    }
    public static void main(String[] args) {
        cumprimento("João");
        cumprimento("Maria");
        media(5,7);
        media(70,35);
    }
}
