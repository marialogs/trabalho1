import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

class ContaBancaria {
    private String titular;
    private double saldo;
    private List<String> extrato = new ArrayList<>();

    public ContaBancaria(String titular) {
        this.titular = titular;
        this.saldo = 0;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido!");
            return;
        }
        saldo += valor;
        extrato.add(String.format(Locale.US, "Depósito: R$ %.2f", valor));
        System.out.println("Depósito realizado com sucesso!");
    }

    public void sacar(double valor) {
        if (valor <= 0 || valor > saldo) {
            System.out.println("Saldo insuficiente ou valor inválido!");
            return;
        }
        saldo -= valor;
        extrato.add(String.format(Locale.US, "Saque: R$ %.2f", valor));
        System.out.println("Saque realizado com sucesso!");
    }

    public void transferir(double valor, String destino) {
        if (valor <= 0 || valor > saldo) {
            System.out.println("Transferência não pôde ser realizada!");
            return;
        }
        saldo -= valor;
        extrato.add(String.format(Locale.US, "Transferência de R$ %.2f para %s", valor, destino));
        System.out.println("Transferência realizada com sucesso!");
    }

    public void consultarSaldo() {
        System.out.printf(Locale.US, "Saldo atual: R$ %.2f%n", saldo);
    }

    public void alterarTitular(String novoTitular) {
        titular = novoTitular;
        System.out.println("Titular alterado com sucesso!");
    }

    public void exibirExtrato() {
        System.out.println("----- Extrato -----");
        if (extrato.isEmpty()) {
            System.out.println("Nenhuma movimentação.");
        } else {
            for (String linha : extrato) {
                System.out.println(linha);
            }
        }
    }
}

public class SistemaBancario {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nome do titular: ");
        String nome = sc.nextLine();
        ContaBancaria conta = new ContaBancaria(nome);

        int opcao;
        do {
            System.out.println("\n1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Consultar saldo");
            System.out.println("5 - Alterar titular");
            System.out.println("6 - Extrato");
            System.out.println("7 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Valor do depósito: ");
                    conta.depositar(sc.nextDouble());
                    break;
                case 2:
                    System.out.print("Valor do saque: ");
                    conta.sacar(sc.nextDouble());
                    break;
                case 3:
                    System.out.print("Transferir para: ");
                    String destino = sc.nextLine();
                    System.out.print("Valor da transferência: ");
                    conta.transferir(sc.nextDouble(), destino);
                    break;
                case 4:
                    conta.consultarSaldo();
                    break;
                case 5:
                    System.out.print("Novo titular: ");
                    conta.alterarTitular(sc.nextLine());
                    break;
                case 6:
                    conta.exibirExtrato();
                    break;
                case 7:
                    System.out.println("Encerrando o sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 7);

        sc.close();
    }
}