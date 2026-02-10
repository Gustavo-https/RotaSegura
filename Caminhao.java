public class Caminhao extends Veiculo {

    private double capacidadeCarga; // em toneladas
    private int quantidadeEixos;
    private double cargaAcumulada;

    public Caminhao(String placa, String modelo, int anoFabricacao,
                    double quilometragemAtual, double valorVeiculo,
                    double capacidadeCarga, int quantidadeEixos) {
        super(placa, modelo, anoFabricacao, quilometragemAtual, valorVeiculo);
        this.capacidadeCarga = capacidadeCarga;
        this.quantidadeEixos = quantidadeEixos;
        this.cargaAcumulada = 0;
    }

    public double getCapacidadeCarga() {
        return capacidadeCarga;
    }

    public int getQuantidadeEixos() {
        return quantidadeEixos;
    }

    public void registrarCarga(double toneladas) {
        this.cargaAcumulada += toneladas;
    }

    @Override
    public boolean precisaRevisao() {
        return getQuilometragemAtual() >= getProximaRevisaoKm()
                || cargaAcumulada >= 500;
    }

    @Override
    public double calcularSeguroAnual() {
        return (getValorVeiculo() * 0.02) + (50 * capacidadeCarga);
    }

    @Override
    protected int intervaloRevisaoKm() {
        return 10000;
    }
}
