import java.util.Scanner;

public class VerificadorIdade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        if (idade < 0) {
            System.out.println("Idade inválida. Informe um valor maior ou igual a 0.");
        } else if (idade < 18) {
            System.out.println("Você é menor de idade.");
        } else if (idade == 18) {
            System.out.println("Você acabou de atingir a maioridade!");
        } else {
            System.out.println("Você é maior de idade.");
        }

        sc.close();
    }  // fecha o main
}      // fecha a classe




