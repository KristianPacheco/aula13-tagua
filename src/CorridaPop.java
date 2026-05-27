public class CorridaPop extends Corrida{


    public CorridaPop(int qtdPassageiros, boolean possuiArCondicionado) {
        super(qtdPassageiros, possuiArCondicionado);
    }

    @Override
    public double calcularValorCorrida(double distancia, double valorBase) {
        return super.calcularValorCorrida(distancia, valorBase) * 0.9;
    }

    @Override
    public String toString() {
        return super.toString() + " - Carros de categoria inferior";
    }
}
