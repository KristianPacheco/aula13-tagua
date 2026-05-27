public class Corrida {
    private int qtdPassageiros;
    private boolean possuiArCondicionado;

    public double calcularValorCorrida(double distancia, double valorBase){
        return distancia * valorBase;
    }

    @Override
    public String toString() {
        if(possuiArCondicionado){
            return "Possui Ar condicionado e podem no máximo " + qtdPassageiros + " passageiros";
        }
        return "Sem Ar condicionado e podem no máximo " + qtdPassageiros + " passageiros";
    }

    public Corrida(int qtdPassageiros, boolean possuiArCondicionado) {
        this.qtdPassageiros = qtdPassageiros;
        this.possuiArCondicionado = possuiArCondicionado;
    }

    public int getQtdPassageiros() {
        return qtdPassageiros;
    }

    public void setQtdPassageiros(int qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }

    public boolean isPossuiArCondicionado() {
        return possuiArCondicionado;
    }

    public void setPossuiArCondicionado(boolean possuiArCondicionado) {
        this.possuiArCondicionado = possuiArCondicionado;
    }
}
