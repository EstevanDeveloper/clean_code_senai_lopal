void main() {

    int VALOR_BASE = 200;
    double PORCENTAGEM_DECRESCIMO = 0.10;
    int VALOR_ACRESCIMO = 15;
    public static double calcularTotal(double valor) {
        if (valor > VALOR_BASE) {
            return valor - (valor * PORCENTAGEM_DECRESCIMO);
        }
        return valor + VALOR_ACRESCIMO;
    }
}