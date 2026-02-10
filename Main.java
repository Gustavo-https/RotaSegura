public class Main {

    public static void main(String[] args) {

        // ===== Criando veículos =====
        Moto moto = new Moto(
                "ABC-1234",
                "Honda CG 160",
                2022,
                0,
                15000,
                160
        );

        Caminhao caminhao = new Caminhao(
                "XYZ-9876",
                "Volvo FH",
                2020,
                0,
                500000,
                25,   // capacidade de carga em toneladas
                6     // quantidade de eixos
        );

        // ===== Seguro =====
        System.out.println("Seguro anual da moto: R$ " + moto.calcularSeguroAnual());
        System.out.println("Seguro anual do caminhão: R$ " + caminhao.calcularSeguroAnual());

        // ===== Rotas =====
        try {
            moto.registrarRota(2800);
            System.out.println("Moto rodou 2800 km");

            moto.registrarRota(300);
            System.out.println("Moto rodou mais 300 km");
        } catch (IllegalStateException e) {
            System.out.println("Moto em manutenção: " + e.getMessage());
        }

        try {
            caminhao.registrarCarga(200);
            caminhao.registrarRota(6000);

            caminhao.registrarCarga(350);
            caminhao.registrarRota(5000);
        } catch (IllegalStateException e) {
            System.out.println("Caminhão em manutenção: " + e.getMessage());
        }

        // ===== Status =====
        System.out.println("\nStatus final:");
        System.out.println("Moto: " + moto.getStatus());
        System.out.println("Caminhão: " + caminhao.getStatus());

        // ===== Finalizando manutenção =====

        System.out.println("\nStatus após manutenção:");
        System.out.println("Moto: " + moto.getStatus());
        System.out.println("Caminhão: " + caminhao.getStatus());
    }
}
