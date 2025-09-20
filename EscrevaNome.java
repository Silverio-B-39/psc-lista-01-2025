package Exe5;

import java.util.Scanner;

public class EscrevaNome {

	public static void main(String[] args) {
		String nome;
		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite o seu nome: ");
		nome = scanner.nextLine();

		System.out.println("Seu nome é!: " + nome);
		scanner.close();
	}
}
