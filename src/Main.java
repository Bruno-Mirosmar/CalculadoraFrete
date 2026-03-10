public class Main {

    public static void main(String[] args) {

        CalculadoraFrete calc = new CalculadoraFrete();

        Transporte caminhao = new Caminhao();
        Transporte navio = new Navio();

        calc.calcular(caminhao, 10);
        calc.calcular(navio, 10);

    }

}