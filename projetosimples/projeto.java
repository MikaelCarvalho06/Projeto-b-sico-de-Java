import java.util.Scanner;

public class VerificaIdadeSimples {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int anoAtual = 2025; // ano fixo
        System.out.print("Digite o ano em que você nasceu: ");
        int anoNascimento = sc.nextInt();

        int idade = anoAtual - anoNascimento;

        System.out.println("Você tem " + idade + " anos.");
        
        if (idade >= 18) {
            System.out.println("Você é maior de idade.");
        } else {
            System.out.println("Você é menor de idade.");
        }

        sc.close();
    }
}
