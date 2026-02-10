public class Moto extends Veiculo {

    private int cilindrada;

    public Moto(String placa, String modelo, int anoFabricacao,
                double quilometragemAtual, double valorVeiculo, int cilindrada) {
        super(placa, modelo, anoFabricacao, quilometragemAtual, valorVeiculo);
        this.cilindrada = cilindrada;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    @Override
    public boolean precisaRevisao() {
        return getQuilometragemAtual() >= getProximaRevisaoKm();
    }

    @Override
    public double calcularSeguroAnual() {
        return getValorVeiculo() * 0.05;
    }

    @Override
    protected int intervaloRevisaoKm() {
        return 3000;
    }
}
