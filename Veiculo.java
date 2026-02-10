public abstract class Veiculo {

    private final String placa;
    private final int anoFabricacao;

    private String modelo;
    private double quilometragemAtual;
    private double valorVeiculo;
    private StatusVeiculo status;

    private double kmUltimaRevisao;

    public Veiculo(String placa, String modelo, int anoFabricacao,
                   double quilometragemAtual, double valorVeiculo) {

        if (placa == null || placa.isEmpty()) {
            throw new IllegalArgumentException("Placa inválida");
        }
        if (anoFabricacao <= 0) {
            throw new IllegalArgumentException("Ano de fabricação inválido");
        }
        if (quilometragemAtual < 0) {
            throw new IllegalArgumentException("Quilometragem inválida");
        }
        if (valorVeiculo <= 0) {
            throw new IllegalArgumentException("Valor do veículo inválido");
        }

        this.placa = placa;
        this.modelo = modelo;
        this.anoFabricacao = anoFabricacao;
        this.quilometragemAtual = quilometragemAtual;
        this.valorVeiculo = valorVeiculo;
        this.status = StatusVeiculo.DISPONIVEL;
        this.kmUltimaRevisao = quilometragemAtual;
    }

    // =======================
    // REGRAS DE NEGÓCIO
    // =======================

    public void registrarRota(double km) {
        if (status == StatusVeiculo.MANUTENCAO) {
            throw new IllegalStateException("Veículo em manutenção não pode entrar em rota");
        }
        if (km <= 0) {
            throw new IllegalArgumentException("Quilometragem deve ser positiva");
        }

        this.status = StatusVeiculo.EM_ROTA;
        this.quilometragemAtual += km;

        if (precisaRevisao()) {
            this.status = StatusVeiculo.MANUTENCAO;
            throw new IllegalStateException("Veículo atingiu limite de revisão e foi enviado para manutenção");
        }

        this.status = StatusVeiculo.DISPONIVEL;
    }

    public void realizarRevisao() {
        this.kmUltimaRevisao = quilometragemAtual;
        this.status = StatusVeiculo.DISPONIVEL;
    }


    public abstract boolean precisaRevisao();

    public abstract double calcularSeguroAnual();

    protected abstract int intervaloRevisaoKm();

    // =======================
    // GETTERS (sem setters perigosos)
    // =======================

    public String getPlaca() {
        return placa;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAnoFabricacao() {
        return anoFabricacao;
    }

    public double getQuilometragemAtual() {
        return quilometragemAtual;
    }

    public double getValorVeiculo() {
        return valorVeiculo;
    }

    public StatusVeiculo getStatus() {
        return status;
    }

    public double getKmUltimaRevisao() {
        return kmUltimaRevisao;
    }

    public double getProximaRevisaoKm() {
        return kmUltimaRevisao + intervaloRevisaoKm();
    }
}
