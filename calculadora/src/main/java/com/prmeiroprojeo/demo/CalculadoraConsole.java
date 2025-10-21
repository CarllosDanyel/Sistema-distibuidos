package com.prmeiroprojeo.demo;

import java.util.Scanner;

public class CalculadoraConsole {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int escolha = -1;

        while (escolha != 0) {
            exibirMenu();
            escolha = scanner.nextInt();

            switch (escolha) {
                case 1:
                    System.out.print("Digite o primeiro número: ");
                    double num1 = scanner.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    double num2 = scanner.nextDouble();
                    System.out.println("Resultado: " + (num1 - num2));
                    break;

                case 2:
                    System.out.print("Digite o primeiro número: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Digite o segundo número: ");
                    num2 = scanner.nextDouble();
                    System.out.println("Resultado: " + (num1 * num2));
                    break;

                case 3:
                    System.out.print("Digite o dividendo: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Digite o divisor: ");
                    num2 = scanner.nextDouble();
                    if (num2 == 0) {
                        System.out.println("Erro: Divisão por zero não é permitida.");
                    } else {
                        System.out.println("Resultado: " + (num1 / num2));
                    }
                    break;

                case 4:
                    System.out.print("Digite o número: ");
                    num1 = scanner.nextDouble();
                    System.out.println("Resultado: " + Math.sqrt(num1));
                    break;

                case 5:
                    System.out.print("Digite o número: ");
                    num1 = scanner.nextDouble();
                    System.out.println("Resultado: " + Math.cbrt(num1));
                    break;

                case 6:
                    System.out.print("Digite a base: ");
                    num1 = scanner.nextDouble();
                    System.out.print("Digite o expoente: ");
                    num2 = scanner.nextDouble();
                    System.out.println("Resultado: " + Math.pow(num1, num2));
                    break;

                case 7:
                    System.out.print("Digite um número inteiro: ");
                    int numInteiro = scanner.nextInt();
                    System.out.println("Resultado: " + Integer.toBinaryString(numInteiro));
                    break;

                case 8:
                    System.out.print("Digite o expoente: ");
                    num1 = scanner.nextDouble();
                    System.out.println("Resultado: " + Math.pow(10, num1));
                    break;

                case 9:
                    System.out.print("Digite um número inteiro: ");
                    numInteiro = scanner.nextInt();
                    if (numInteiro < 0) {
                        System.out.println("Erro: Fatorial de número negativo não é definido.");
                    } else {
                        System.out.println("Resultado: " + calcularFatorial(numInteiro));
                    }
                    break;

                case 10:
                    System.out.println("Valor de PI: " + Math.PI);
                    break;

                case 0:
                    System.out.println("Encerrando a calculadora. Até logo!");
                    break;

                default:
                    System.out.println("Opção inválida. Tente novamente.");
                    break;
            }
            System.out.println("-----------------------------------");
        }

        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("===== Calculadora =====");
        System.out.println("1: Subtração");
        System.out.println("2: Multiplicação");
        System.out.println("3: Divisão");
        System.out.println("4: Raiz Quadrada");
        System.out.println("5: Raiz Cúbica");
        System.out.println("6: Potência");
        System.out.println("7: Decimal para Binário");
        System.out.println("8: Potência de 10");
        System.out.println("9: Fatorial");
        System.out.println("10: Valor de PI");
        System.out.println("0: Sair");
        System.out.print("Opção: ");
    }

    private static long calcularFatorial(int n) {
        if (n == 0) return 1;
        long resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }
        return resultado;
    }
}