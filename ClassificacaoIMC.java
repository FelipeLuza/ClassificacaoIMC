import java.util.Scanner;

public class ClassificacaoIMC {
    public static void main(String[] args) {
        Scanner lerTeclado = new Scanner(System.in);

        System.out.print("Digite seu nome: ");
        String nome = lerTeclado.nextLine();

        System.out.print("Digite seu gênero (M/F/N): ");
        char genero = lerTeclado.nextLine().charAt(0);

        System.out.print("Digite sua altura em metros: ");
        double altura = lerTeclado.nextDouble();

        System.out.print("Digite seu peso em kg: ");
        double peso = lerTeclado.nextDouble();

        double imc = peso / (altura * altura);
        String classificacao = "";

        switch (genero) {
            case 'M':
            case 'm':
                if (imc < 20) classificacao = "Abaixo do Normal";
                else if (imc <= 24.9) classificacao = "Normal";
                else if (imc <= 29.9) classificacao = "Obesidade Leve";
                else if (imc <= 39.9) classificacao = "Obesidade Moderada";
                else classificacao = "Obesidade Mórbida";
                break;
            case 'F':
            case 'f':
                if (imc < 19) classificacao = "Abaixo do Normal";
                else if (imc <= 23.9) classificacao = "Normal";
                else if (imc <= 28.9) classificacao = "Obesidade Leve";
                else if (imc <= 38.9) classificacao = "Obesidade Moderada";
                else classificacao = "Obesidade Mórbida";
                break;
            case 'N':
            case 'n':
                if (imc < 19) classificacao = "Abaixo do Normal";
                else if (imc <= 23.9) classificacao = "Normal";
                else if (imc <= 28.9) classificacao = "Obesidade Leve";
                else if (imc <= 38.9) classificacao = "Obesidade Moderada";
                else classificacao = "Obesidade Mórbida";
                break;
        }

        System.out.println("\nNome: " + nome);
        System.out.println("Gênero: " + genero);
        System.out.println("Altura: " + altura + " m");
        System.out.println("Peso: " + peso + " kg");
        System.out.printf("IMC: %.2f\n", imc);
        System.out.println("Classificação: " + classificacao);

        lerTeclado.close();
    }
}