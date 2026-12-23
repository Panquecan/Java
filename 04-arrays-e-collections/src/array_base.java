public class array_base {
    void main(){
        String[] carros = new String[5];
        String[] frutas = {"Maçã","Banana","Laranja","Morango","Melancia"};
        carros[0] = "Camaro";
        carros[1] = "Ford";
        carros[2] = "Ferrari";
        carros[3] = "Lamborghini";
        carros[4] = "Opala";

        for(int i = 0; i < carros.length; i++){
            System.out.println("Quem me dera se eu tivesse um(a) " +carros[i]);
        }
        for (int i = 0; i < frutas.length; i++){
            System.out.println("Eu gosto de " +frutas[i] + " :)");
        }
        
        int num[] = {2,5,7,2,8,1,6,3}; 
        int sum = 0;
        double med = 0;
        for (int i = 0; i < num.length; i++){
            sum += num[i];
        }
        for  (int i = 0; i < num.length; i++){
            med = (sum)/num.length;
        }
        System.out.println("A soma dos números é "+ sum);
        System.out.println("A média dos números é "+ med);
    }
}
