package Operadores;

public class Logico {
    boolean emailCerto = true;
    boolean senhaCerto = true;

    boolean fezResumo = false;
    boolean fezSimulado = true;
    void main(){
        System.out.println("Login");
        System.out.println("Pode logar?: " + (emailCerto && senhaCerto));
        System.out.println("Não pode logar?: " + !(emailCerto && senhaCerto));
        System.out.println("Estudou?: " + (fezResumo || fezSimulado));
    }
}


