public class CalculadoraFrete {
    public void calcular(Transporte transporte, double peso){

        double custo = transporte.calcularCusto(peso);
        System.out.println("Frete: " + custo);

    }

}
