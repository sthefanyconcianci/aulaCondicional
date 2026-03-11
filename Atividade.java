package aulaCondicional;

import java.util.Scanner;

public class Atividade {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);

		double nota1, nota2, nota3, nota4, media;

		System.out.println("Sistema de Notas");

		System.out.print("Informe a 1ª nota: ");
		nota1 = ler.nextDouble();

		System.out.print("Informe a 2ª nota: ");
		nota2 = ler.nextDouble();

		System.out.print("Informe a 3ª nota: ");
		nota3 = ler.nextDouble();

		System.out.print("Informe a 4ª nota: ");
		nota4 = ler.nextDouble();

		media = (nota1 + nota2 + nota3 + nota4) / 4;

		System.out.println("Média final: " + media);

		if (media >= 7.0) {
			System.out.println("Resultado: Aprovado");
		} else {
			System.out.println("Resultado: Reprovado");
		}
		ler.close();

	}

}