void main() {
    class GerenciadorNotas {

        public static void main(String[] args) {
            double[] notas = {8.5, 7.0, 9.2, 6.8, 8.0};

            double soma = somarNotas(notas);
            double media = calcularMedia(soma, notas.length);
            double maiorNota = encontrarMaiorNota(notas);

            exibirResultados(notas, soma, media, maiorNota);
        }

        public static double somarNotas(double[] notas) {
            double soma = 0.0;
            for (double nota : notas) {
                soma += nota;
            }
            return soma;
        }

        public static double calcularMedia(double soma, int quantidade) {
            if (quantidade == 0) {
                return 0.0;
            }
            return soma / quantidade;
        }

        public static double encontrarMaiorNota(double[] notas) {
            if (notas.length == 0) {
                return 0.0;
            }

            double maior = notas[0];
            for (int i = 1; i < notas.length; i++) {
                if (notas[i] > maior) {
                    maior = notas[i];
                }
            }
            return maior;
        }

        public static void exibirResultados(double[] notas, double soma, double media, double maiorNota) {
            System.out.println("=== Resumo das Notas ===");
            System.out.print("Notas: ");
            for (int i = 0; i < notas.length; i++) {
                System.out.print(notas[i]);
                if (i < notas.length - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println();
            System.out.printf("Soma total: %.2f%n", soma);
            System.out.printf("Média: %.2f%n", media);
            System.out.printf("Maior nota: %.2f%n", maiorNota);
        }
    }
}