public class CorridaLuxo extends Corrida{


    public CorridaLuxo(int qtdPassageiros, boolean possuiArCondicionado) {
        super(qtdPassageiros, possuiArCondicionado);
    }

    @Override
    public double calcularValorCorrida(double distancia, double valorBase) {
        return super.calcularValorCorrida(distancia, valorBase) * 1.3;
    }

    @Override
    public String toString() {
        return super.toString() + " - Carro de categoria superior";
    }
}
