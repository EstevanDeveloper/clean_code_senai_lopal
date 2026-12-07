void main() {




    public class calculo_de_bonus {
        static final double TAXA_BONUS = 0.2;
        public static double CalcularValor(double salarioBase) {
            double valorFinal = salarioBase * TAXA_BONUS;
            return valorFinal;
        }
    }
}