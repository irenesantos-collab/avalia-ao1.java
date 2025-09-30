import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[8];

        // Recebe as 8 notas bimestrais
        for (int i = 0; i < 8; i++) {
            System.out.print("Digite a nota do " + (i + 1) + "º bimestre: ");
            notas[i] = scanner.nextDouble();
        }

        // Exibir as médias bimestrais (são as próprias notas)
        System.out.println("\nMédias Bimestrais:");
        for (int i = 0; i < 8; i++) {
            System.out.printf("Bimestre %d: %.2f%n", i + 1, notas[i]);
        }

        // Calcular médias semestrais
        double mediaSemestre1 = 0;
        double mediaSemestre2 = 0;

        for (int i = 0; i < 4; i++) {
            mediaSemestre1 += notas[i];
        }
        mediaSemestre1 /= 4;

        for (int i = 4; i < 8; i++) {
            mediaSemestre2 += notas[i];
        }
        mediaSemestre2 /= 4;

        // Calcular média final
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2;

        // Exibir resultados finais
        System.out.println("\nMédias Semestrais:");
        System.out.printf("1º Semestre: %.2f%n", mediaSemestre1);
        System.out.printf("2º Semestre: %.2f%n", mediaSemestre2);

        System.out.printf("\nMédia Final do Ano: %.2f%n", mediaFinal);

        // Opcional: situação do aluno
        if (mediaFinal >= 7.0) {
            System.out.println("Situação: Aprovado");
        } else if (mediaFinal >= 5.0) {
            System.out.println("Situação: Recuperação");
        } else {
            System.out.println("Situação: Reprovado");
        }

        scanner.close();
    }
}
