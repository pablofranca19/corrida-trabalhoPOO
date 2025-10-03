package entities;

public class Veiculo {

    private int velocidadeVeiculo;
    private int distanciaVeiculo;

    public Veiculo () {

    }

    public Veiculo(int velocidadeVeiculo, int distanciaVeiculo) {
        this.velocidadeVeiculo = velocidadeVeiculo;
        this.distanciaVeiculo = distanciaVeiculo;
    }

    public int getVelocidadeVeiculo() {
        return velocidadeVeiculo;
    }

    public void setVelocidadeVeiculo(int velocidadeVeiculo) {
        this.velocidadeVeiculo = velocidadeVeiculo;
    }

    public int getDistanciaVeiculo() {
        return distanciaVeiculo;
    }

    public void novaDistancia (int velocidadeVeiculo) {
        this.distanciaVeiculo += velocidadeVeiculo;
    }
}
