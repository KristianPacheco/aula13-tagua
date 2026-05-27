import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Corrida corrida;
        boolean continua;
        String teste;
        do {
            System.out.println("Escolha o tipo de corrida: \n1-Pop\n2-Normal\n3-Luxo");
            int opcao = teclado.nextInt();
            switch (opcao) {
                case 1:
                    corrida = new CorridaPop(2, false);
                    continua = confimarCorrida(teclado, corrida);
                    break;
                case 2:
                    corrida = new CorridaNormal(4, false);
                    continua = confimarCorrida(teclado, corrida);
                    break;
                case 3:
                    corrida = new CorridaLuxo(4, true);
                    continua = confimarCorrida(teclado, corrida);
                    break;
                default:
                    System.out.println("Opção inválida");
                    continua = true;
                    break;
            }
        }while(!continua);
    }

    private static boolean confimarCorrida(Scanner teclado, Corrida corrida) {
        System.out.println("Informe a distância: ");
        double distancia = teclado.nextDouble();
        System.out.println("Valor da corrida: " + corrida.calcularValorCorrida(distancia, 5));
        System.out.println(corrida);
        System.out.println("Deseja confirmar? \n1-Sim\n2-Não");
        int opcao = teclado.nextInt();
        if(opcao == 1){
            System.out.println("Carro a caminho!");
            return true;
        }
        return false;
    }
}