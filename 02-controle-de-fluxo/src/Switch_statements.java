public class Switch_statements {
    void main(){
        System.out.println("Qual dia é hoje em número? (1,2,3,...)");
        String resposta = IO.readln();
        int diaDaSemana = Integer.parseInt(resposta);
        switch(diaDaSemana){
            case 1:
                System.out.println("O " + diaDaSemana + "° dia da semana é Domingo");
                break;
            case 2:
                System.out.println("O " + diaDaSemana + "° dia da semana é Segunda-feira");
                break;
            case 3:
                System.out.println("O " + diaDaSemana + "° dia da semana é Terça-feira");
                break;
            case 4:
                System.out.println("O " + diaDaSemana + "° dia da semana é Quarta-feira");
                break;
            case 5:
                System.out.println("O " + diaDaSemana + "° dia da semana é Quinta-feira");
                break;
            case 6:
                System.out.println("O " + diaDaSemana + "° dia da semana é Sexta-feira");
                break;
            case 7:
                System.out.println("O " + diaDaSemana + "° dia da semana é Sábado");
                break;
            default:
                System.out.println("A semana tem 7 dias. " + diaDaSemana + "° dia é inválido");
                break;
        }
    }
}
