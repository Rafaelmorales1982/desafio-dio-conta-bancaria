import java.util.Scanner;

public class ContaTerminal {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o número da conta: ");
        int numero = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Digite a agência: ");
        String agencia = scanner.nextLine();

        System.out.println("Digite o nome do cliente: ");
        String nomeCliente = scanner.nextLine();

        double saldo = 237.48;

        System.out.printf("Número da conta: %d  Agência: %s Nome Cliente: %s Saldo: R$ %.2f  já está disponínel para saque", numero, agencia, nomeCliente, saldo);
        System.out.println("Obrigaod");

        scanner.close();

    }

}
