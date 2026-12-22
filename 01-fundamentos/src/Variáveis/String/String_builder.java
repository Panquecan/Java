package Variáveis.String;

public class String_builder {
    void main(){
        StringBuilder saudacao = new StringBuilder("Olá");
        saudacao.append(", tudo bem com você?");
        System.out.println(saudacao);
        StringBuilder pets = new StringBuilder("Eu gosto de gatos");
        pets.insert(17," pretos");
        pets.replace(12,17,"cachorros");
        pets.delete(22,29);
        System.out.println(pets);
    }
}
