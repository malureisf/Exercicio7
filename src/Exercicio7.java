//nome:MARIA LUIZA REIS FERREIRA
// matricula:1261929715
import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        double nota;

        // 1. Entrada de dados com validação
        System.out.print("Digite a nota (0 a 100): ");
        nota = leitor.nextDouble();

        // O laço continua enquanto a nota for inválida
        while (nota < 0 || nota > 100) {
            System.out.println("Nota inválida. Tente novamente.");
            System.out.print("Digite a nota (0 a 100): ");
            nota = leitor.nextDouble();
        }

        // 2. Classificação da nota (Conceito)
        String conceito;

        if (nota >= 90) {
            conceito = "A";
        } else if (nota >= 75) {
            conceito = "B";
        } else if (nota >= 60) {
            conceito = "C";
        } else {
            conceito = "D (Reprovado)";
        }

        // 3. Exibição do resultado
        System.out.println("Conceito: " + conceito);

        leitor.close();
    }
}