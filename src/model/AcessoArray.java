package model;

import java.util.InputMismatchException;
import java.util.Scanner;

public class AcessoArray {
    public static void main(String[] args) {
        int[] numeros = new int[5];

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite 5 numeros inteiros:");
            for (int i = 0; i < numeros.length; i++) {
                System.out.print("Numero [" + i + "]: ");
                numeros[i] = scanner.nextInt();
            }

            System.out.print("\nDigite o indice que deseja acessar (0 a 4): ");
            int indice = scanner.nextInt();

            System.out.println("Valor no indice " + indice + ": " + numeros[indice]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Erro: indice invalido. Escolha um valor entre 0 e 4.");
        } catch (InputMismatchException e) {
            System.out.println("Erro: entrada invalida. Digite apenas numeros inteiros.");
        }
    }
}