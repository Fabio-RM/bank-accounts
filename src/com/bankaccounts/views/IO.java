package com.bankaccounts.views;

import java.util.Scanner;

public class IO {
    private Scanner input = new Scanner(System.in);

    public int requestAccountNumber() {
        return getIntInput("Digite o número da conta: ");
    }

    public double requestAmount() {
        return getDoubleInput("Digite o valor: R$ ");
    }

    public String requestDate() {
        return getStringInput("Digite a data (dd/MM/yyyy): ");
    }

    public String requestDescription() {
        return getStringInput("Digite a descrição da operação: ");
    }

    public String getStringInput(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }

    public int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número inteiro.");
            }
        }
    }

    public double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Double.parseDouble(input.nextLine().trim().replace(',', '.'));
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um valor numérico.");
            }
        }
    }


}
